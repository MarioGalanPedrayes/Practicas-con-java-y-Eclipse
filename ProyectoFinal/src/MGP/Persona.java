package MGP;

import java.io.Serializable;

public class Persona implements Serializable{ //Si no implemento en la clase "Persona" que sea serializable, da una exception
	
	String nombre;
	String apellido;
	String DNI;
	float saldoActual;
	
	/*Operación deseada no debe de ser un atributo de la clase persona*/
	
	
	
	/*Los datos de persona podrían estar en un fichero con todos sus datos, pero como no se
	 * realiza control de ficheros, hacemos que esté en una clase (a la que
	 * podríamos añadir el campo contraseña), en otro 
	 * fichero tendríamos los DNIs y Contraseñas como identificadores y tras abrirlos
	 * y leerlos, los cotejaríamos, y si coinciden, permitimos su modificación. Al desconectar
	 * el cliente podríamos grabar los nuevos datos de persona en el fichero con los datos
	 * del cliente 
	 * */
	public Persona(String nombre, String apellido, String DNI, float saldo) {
		this.nombre = nombre;
		this.apellido = apellido;
		this.DNI = DNI;
		this.saldoActual = saldo;
	}
	
	public String getNombre() {
		
		return nombre;
	}
	
	public String getApellido() {
		
		return apellido;
	}
	
	public String getDNI() {
		return DNI;
	}

	public float getSaldoActual() {
		return saldoActual;
	}
	
	public void setSaldoActual(float saldo) {
		saldoActual = saldoActual + saldo;
	}
	

}
