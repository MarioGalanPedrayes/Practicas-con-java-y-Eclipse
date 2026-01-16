package TCP4;

import java.io.Serializable;

public class Persona implements Serializable{
	String nombre;
	String apellido;
	int edad;
	
	public Persona() {
		
	}
	
	public Persona(String nombreRecibido, String apellidoRecibido, int edadRecibida) {
		this.nombre = nombreRecibido;
		this.apellido = apellidoRecibido;
		this.edad = edadRecibida;
	}
	
	public void setNombre(String nombreRecibido) {
		this.nombre = nombreRecibido;
	}
	
	public void setApellido(String apellidoRecibido) {
		this.apellido = apellidoRecibido;
	}
	
	public void setEdad(int edadRecibido) {
		this.edad = edadRecibido;
	}
	public String getNombre() {
		return nombre;
	}
	
	public String getApellido() {
		return apellido;
	}

	public int getEdad() {
		return edad;
	}

}
