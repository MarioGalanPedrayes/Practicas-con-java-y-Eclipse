package TCP5;

import java.io.Serializable;

public class Persona implements Serializable{
	
	String nombre;
	String apellido;
	
	public Persona(String nombreRecibido, String apellidoRecibido) {
		this.nombre = nombreRecibido;
		this.apellido = apellidoRecibido;
	}
	
	public String getNombre() {
		return nombre;
	}
	
	public String getApellido() {
		return apellido;
	}

}
