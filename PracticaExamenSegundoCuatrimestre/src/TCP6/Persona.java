package TCP6;

import java.io.Serializable;

public class Persona implements Serializable{
	String nombre;
	String apellidos;
	public Persona(String nombre, String apellidos) {
		this.nombre = nombre;
		this.apellidos = apellidos;
	}
	
	public  String  getNombre() {
		return nombre;
	}
	public  String getApellidos() {
		return apellidos;
	}

}
