package Practica1;

import java.io.Serializable;

public  class Persona implements Serializable{
	/*MUY IMPORTANTE SERIALIZAR LA CLASE*/
	String nombre;
	String apellido;
	public Persona(String nombre, String apellido) {
		this.nombre = nombre;
		this.apellido = apellido;
	}
	
	public String getNombre() {
		return nombre;
	}
	
	public String getApellido() {
		return apellido;
	}
	
	public String getDesdeCliente() {
		return "El objeto se ha pasado del hiloServidor"
				+ "al cliente y se escribe desde cliente";
	}

}
