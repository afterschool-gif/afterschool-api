package majotech.afterschoolapi.models.service;

import majotech.afterschoolapi.models.entity.Usuario;

// Interfaz del servicio de usuarios: define los métodos del registro y del inicio de sesión
public interface UsuarioService {

    // Registro: guarda un usuario nuevo
    public Usuario save(Usuario u);

    // Inicio de sesión: devuelve un mensaje según el resultado de la autenticación
    public String login(String user, String ctr);
}