package majotech.afterschoolapi.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import majotech.afterschoolapi.models.entity.Usuario;
import majotech.afterschoolapi.models.service.UsuarioService;

// Controlador de usuarios: expone las rutas del registro y del inicio de sesión
@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    // Spring inyecta el servicio de usuarios
    @Autowired
    UsuarioService usuarioService;

    // POST /api/usuarios: registra un usuario nuevo
    @PostMapping
    public Usuario guardar(@RequestBody Usuario u) {
        return usuarioService.save(u);
    }

    // POST /api/usuarios/login: valida usuario y contraseña
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody Usuario usuario) {
        String mensaje = usuarioService.login(usuario.getUsername(), usuario.getPassword());
        return ResponseEntity.ok(mensaje);
    }
}