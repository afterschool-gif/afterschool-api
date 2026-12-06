package majotech.afterschoolapi.models.service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import majotech.afterschoolapi.models.entity.Profesor;
import majotech.afterschoolapi.repository.ProfesorRepository;

@Service
public class ProfesorServiceImpl implements ProfesorService {

    @Autowired
    private ProfesorRepository profesorRepository;

    @Override
    public Optional<Profesor> findById(String id) {
        return profesorRepository.findById(id);
    }

    @Override
    public List<Profesor> findAll() {
        return profesorRepository.findAll();
    }

    @Override
    public Profesor save(Profesor profesor) {
        return profesorRepository.save(profesor);
    }

    @Override
    public void deleteById(String id) {
        profesorRepository.deleteById(id);
    }
}