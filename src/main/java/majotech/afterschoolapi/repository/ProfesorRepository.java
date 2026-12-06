package majotech.afterschoolapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import majotech.afterschoolapi.models.entity.Profesor;

public interface ProfesorRepository  extends JpaRepository<Profesor, String> {

}
