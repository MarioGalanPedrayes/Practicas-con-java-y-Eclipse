package MGP;

import java.io.Serializable;

public class Cuentas implements Serializable{ //Si no implemento en la clase "Persona" que sea serializable, da una exception
	
	String nombre;
	String apellido;
	String DNI;
	Boolean identificado = false; //Por defecto el cliente no esta identificado
	int operacionDeseada; //Creado para, en caso de que deseemos hacerlo como metodo, poder rescatarlo desde la clase persona
	
	float saldoActual;

	
	Persona usuariosRegistrados[]  = new Persona[5];
	
	public Cuentas() { 
		
		CrearCuentas();
		
	}
	
	private void CrearCuentas() {
		
		for(int i = 0; i<usuariosRegistrados.length; i++) {
			/*Datos válidos para comprobar:
			 * 0
			 * 11111111
			 * 22222222
			 * 33333333
			 * 44444444
			 */
			usuariosRegistrados[i] = new Persona("Nombre" + i, "Apellido " + i , Integer.toString(11111111 * i), (float) (Math.random()*1000));
		}
	}

	public boolean ComprobarDNI(String DNIrecibido) {
		for(int i = 0; i<usuariosRegistrados.length; i++) {
			//Si existe el DNI en los pregrabados
			if(usuariosRegistrados[i].getDNI().equals(DNIrecibido)) {
				DNI = DNIrecibido;
				nombre = usuariosRegistrados[i].getNombre();
				apellido = usuariosRegistrados[i].getApellido();
				saldoActual = usuariosRegistrados[i].getSaldoActual();
				
				return true;
				
			}
		}
		return false;
		
		
	}
	public synchronized  String  getNombre() {
		return nombre;
	}
	
	public synchronized  String getApellido() {
		
		return apellido;
	}
	
	public synchronized  String getDNI() {
		return DNI;
	}
	
	public synchronized  float getSaldoActual() {
		return saldoActual;
	}
	
	public synchronized  void setSaldoActual(float saldo) {
		saldoActual = saldoActual + saldo;
	}
		

}
