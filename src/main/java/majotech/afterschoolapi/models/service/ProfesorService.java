package majotech.afterschoolapi.models.service;

import java.util.List;
import java.util.Optional;
import majotech.afterschoolapi.models.entity.Profesor;

public interface ProfesorService {
	Optional<Profesor> findById(String id);   // buscar uno por documento
    List<Profesor> findAll();                  // listar todos
    Profesor save(Profesor profesor);          // guardar o actualizar
    void deleteById(String id);                // eliminar
    
}
