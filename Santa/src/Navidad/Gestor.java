package Navidad;

import java.util.concurrent.Semaphore;

public class Gestor {

	
	public static void main(String[]args) {
		ubicacionCompartida uc = new ubicacionCompartida();
		
		Semaphore semSanta = new Semaphore(0);
		Semaphore semElfo = new Semaphore(0);
		Semaphore semRenos = new Semaphore(0);
		Semaphore mutex = new Semaphore(1);
		//Semaphore semFinal = new Semaphore(0);
		Semaphore semCabana = new Semaphore(1);
		
		Santa san = new Santa(semSanta, semElfo, semRenos, mutex, semCabana, uc);
		
		String[] renos =  {"Donner", "Blitzen", "Vixen", "Cupid", "Comet", "Dasher", "Dancer", "Prancer", "Rudolph"};

		
		for(int i=0; i<1000; i++) {
			
			(new Elfos(semSanta, semElfo, mutex, semCabana, i, uc)).start();
			
		}
		for(int i=0; i<renos.length; i++) {
			(new Renos(semSanta, semRenos, mutex, semCabana, renos[i], uc)).start();
		}
		san.run();
		
		
	}
}

