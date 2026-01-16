package Semaforos;

import java.util.concurrent.Semaphore;

public class Gestor {

	public static void main(String[]args) {
		Semaphore semCocinero = new Semaphore(1); //Perrito listo para cuando llegue el primer cliente
		Semaphore mutex = new Semaphore(1);
		MostradorCompartido ubicacionCompartida = new MostradorCompartido();
		
		Cocinero cn = new Cocinero(semCocinero, mutex, ubicacionCompartida);
		Cliente cl = new Cliente(semCocinero, mutex, ubicacionCompartida);
		
		cl.start();
		cn.start();
	}
}
