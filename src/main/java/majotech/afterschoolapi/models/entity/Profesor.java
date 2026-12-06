package majotech.afterschoolapi.models.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "profesor")

public class Profesor {
	
	 @Id
	    @Column(name = "id_profesor", length = 13)
	    private String idProfesor;

	    @Column(name = "nombre", length = 40)
	    private String nombre;

	    @Column(name = "apellido", length = 40)
	    private String apellido;

	    @Column(name = "materia", length = 60)
	    private String materia;

	    @Column(name = "idiomas", length = 60)
	    private String idiomas;

		public String getIdProfesor() {
			return idProfesor;
		}

		public void setIdProfesor(String idProfesor) {
			this.idProfesor = idProfesor;
		}

		public String getNombre() {
			return nombre;
		}

		public void setNombre(String nombre) {
			this.nombre = nombre;
		}

		public String getApellido() {
			return apellido;
		}

		public void setApellido(String apellido) {
			this.apellido = apellido;
		}

		public String getMateria() {
			return materia;
		}

		public void setMateria(String materia) {
			this.materia = materia;
		}

		public String getIdiomas() {
			return idiomas;
		}

		public void setIdiomas(String idiomas) {
			this.idiomas = idiomas;
		}

	    
		
}
