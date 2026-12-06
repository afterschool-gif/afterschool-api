package majotech.afterschoolapi.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import majotech.afterschoolapi.models.entity.Profesor;
import majotech.afterschoolapi.models.service.ProfesorService;

@RestController
@RequestMapping("/api/profesores")

//Permite al front de VUE utilice esta API
@CrossOrigin(origins = "*", methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.DELETE, RequestMethod.PUT})
public class ProfesorController {

    @Autowired
    private ProfesorService profesorService;

    // GET: buscar una persona por documento
    @GetMapping("/{id}")
    public Optional<Profesor> buscarPorId(@PathVariable("id") String id) {
        return profesorService.findById(id);
    }

    // GET: listar todo el profesorado
    @GetMapping("/listar")
    public List<Profesor> listarTodos() {
        return profesorService.findAll();
    }

    // POST: guardar una persona nueva
    @PostMapping
    public Profesor guardar(@RequestBody Profesor profesor) {
        return profesorService.save(profesor);
    }

    // PUT: actualizar los datos de una persona que ya existe
    @PutMapping("/actualizar/{id}")
    public Profesor actualizar(@RequestBody Profesor p, @PathVariable("id") String id) {
        Profesor pBD = profesorService.findById(id).get();
        pBD.setNombre(p.getNombre());
        pBD.setApellido(p.getApellido());
        pBD.setMateria(p.getMateria());
        pBD.setIdiomas(p.getIdiomas());
        return profesorService.save(pBD);
    }

    // DELETE: eliminar una persona por documento
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable("id") String id) {
        profesorService.deleteById(id);
    }
}