package TCP3Objeto;

import java.io.Serializable;

public class Persona implements Serializable {

	String nombre;
	int edad;
	
	public Persona(String nombreRecibido, int edadRecibida) {
		this.nombre = nombreRecibido;
		this.edad = edadRecibida;
	}
	
	public String getNombre() {
		return nombre;
	}
	public int getEdad() {
		return edad;
	}
}
