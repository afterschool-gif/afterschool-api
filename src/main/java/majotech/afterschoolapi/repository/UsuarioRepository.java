package majotech.afterschoolapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import majotech.afterschoolapi.models.entity.Usuario;

// Repositorio de Usuario: hereda los métodos de JpaRepository
// y declara uno para buscar por nombre de usuario
@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    // Spring arma la consulta a partir del nombre del método
    Usuario findByUsername(String user);
}