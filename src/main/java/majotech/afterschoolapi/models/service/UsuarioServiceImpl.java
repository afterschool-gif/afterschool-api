package majotech.afterschoolapi.models.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import majotech.afterschoolapi.models.entity.Usuario;
import majotech.afterschoolapi.repository.UsuarioRepository;

// Implementación del servicio de usuarios: aquí va la lógica del registro y del login
@Service
public class UsuarioServiceImpl implements UsuarioService {

    // Spring inyecta el repositorio para acceder a la tabla usuario
    @Autowired
    UsuarioRepository usuarioRepository;

    // Registro: guarda el usuario en la base de datos
    @Override
    public Usuario save(Usuario u) {
        return usuarioRepository.save(u);
    }

    // Inicio de sesión: busca el usuario y compara la contraseña
    @Override
    public String login(String user, String ctr) {

        Usuario usuario = usuarioRepository.findByUsername(user);

        // Si no existe ese nombre de usuario
        if (usuario == null) {
            return "Usuario no encontrado";
        }

        // Si existe, pero la contraseña no coincide
        if (!usuario.getPassword().equals(ctr)) {
            return "Contraseña incorrecta";
        }

        // Usuario y contraseña correctos
        return "Inicio de sesión exitoso";
    }
}