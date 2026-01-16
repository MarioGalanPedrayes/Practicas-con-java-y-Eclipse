package Semaphoros;

import java.util.concurrent.Semaphore;

public class Gestor {
	
	Semaphore mutex;
	Semaphore cajeraLibre = new Semaphore(0);
	
	public static void main(String[]args) {
		Semaphore mutex= new Semaphore(1);
		Semaphore cajeraLibre = new Semaphore(0);
		Semaphore clienteComprando = new Semaphore(1);
		String [] productos = new String[4] ;
		productos[0] = "Producto 1";
		productos[1] = "Producto 2";
		productos[2] = "Producto 3";
		productos[3] = "Producto 4";
		
		Buffer ubicacionCompartida = new Buffer(productos);
		
		Cliente cl = new Cliente(ubicacionCompartida, mutex, cajeraLibre, clienteComprando);
		
		Cajera ca = new Cajera(ubicacionCompartida, "Juana" , cl, mutex, cajeraLibre, clienteComprando);
		cl.start();
		ca.start();
	}

}
