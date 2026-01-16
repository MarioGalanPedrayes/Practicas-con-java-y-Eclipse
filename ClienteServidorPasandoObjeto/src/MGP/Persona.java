package MGP;

import java.io.Serializable;

public class Persona implements Serializable{ //Si no implemento en la clase "Persona" que sea serializable, da una exception
	
	String nombre;
	String apellido;
	String DNI;
	Boolean identificado = false; //Por defecto el cliente no esta identificado
	int operacionDeseada; //Creado para, en caso de que deseemos hacerlo como metodo, poder rescatarlo desde la clase persona
	
	
	/*Operación deseada no debe de ser un atributo de la clase persona*/
	
	
	float saldoActual = 2000;
	/*Los datos de persona podrían estar en un fichero con todos sus datos, pero como no se
	 * realiza control de ficheros, hacemos que esté en una clase (a la que
	 * podríamos añadir el campo contraseña), en otro 
	 * fichero tendríamos los DNIs y Contraseñas como identificadores y tras abrirlos
	 * y leerlos, los cotejaríamos, y si coinciden, permitimos su modificación. Al desconectar
	 * el cliente podríamos grabar los nuevos datos de persona en el fichero con los datos
	 * del cliente 
	 * */
	public Persona(String nombre, String apellido, String DNI) {
		this.nombre = nombre;
		this.apellido = apellido;
		this.DNI = DNI;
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
	/*¿Se ha identificado el cliente?*/
	public boolean getIdentificado() {
		return identificado;
	}
	
	public void setIdentificado(boolean identificado) {
		this.identificado = identificado;
	}
	public float getSaldoActual() {
		return saldoActual;
	}
	
	public void setSaldoActual(float saldo) {
		saldoActual = saldoActual + saldo;
	}
	
/*Aunque los siguientes métodos no los uso, otra opción es usar
 * una variable de la clase para rescatar la opción seleccionada del cliente
 * de forma que podemos recatarla mediante getOperacionDeseada y enviar
 * la opción deseada mediante setOperacionDeseada
 * 
 * El posible problema es que ahora compruebo strings, de forma que aquí comprobariamos
 * ints, y si meten un caracter no numérico, daría una NumberFormatException, teniendo que controlara
 * y cerrando la conexión cuando se produzca. Como considero que es muy cansado que cada vez
 * que el cliente se equivoque tenga que volver a conectarse e identificarse, creo que es mejor usar strings
 * 
 * En el caso del dinero si que la controlo, porque al ser un tema más sensible (modificación de una cuenta bancaria)
 * entiendo que es preferible la desconexión a posibles modificaciones maliciosas de la cuenta
 */
	public int getOperacionDeseada() {
		return operacionDeseada;
	}
	
	public void setOperacionDeseada(int operacionDeseada) {
		this.operacionDeseada = operacionDeseada;
	}
	
	

}
