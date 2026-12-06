package majotech.afterschoolapi.models.entity;

import jakarta.persistence.*;

// Entidad Usuario: representa la tabla usuario de afterschool_web
@Entity
@Table(name = "usuario")
public class Usuario {

    // Llave primaria autoincremental
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_usuario")
    private Long id;

    @Column(name = "nombre_usuario")
    private String username;

    @Column(name = "contrasena")
    private String password;

    // Constructor vacío que necesita JPA
    public Usuario() {
    }

    // Constructor con todos los atributos
    public Usuario(Long id, String username, String password) {
        this.id = id;
        this.username = username;
        this.password = password;
    }
 // Getters y setters
    
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

   

}