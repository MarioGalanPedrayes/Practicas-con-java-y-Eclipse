package Navidad;

import java.util.concurrent.Semaphore;

public class Renos extends Thread{
	Semaphore semSanta;
	Semaphore semRenos;
	Semaphore mutex;
	Semaphore semCabana;
	String nombre;
	ubicacionCompartida uc;
	public Renos(Semaphore semSanta, Semaphore semRenos, Semaphore mutex, Semaphore semCabana, String nombre, ubicacionCompartida uc) {
		this.semSanta = semSanta;
		this.semRenos = semRenos;
		this.mutex = mutex;
		this.semCabana = semCabana;
		this.nombre = nombre;
		this.uc = uc;
	}
	
	public void run() {
		
		
		try {
			Thread.sleep((int)(Math.random()*500));
			
			semRenos.release(1);
			
			semCabana.acquire();
			System.err.println("Ha llegado el reno " + nombre);
			mutex.acquire();
			uc.setSumRenosTotales();
			if(uc.getSumRenosTotales() == 9) {
				uc.setEsFinal();
				System.err.println("Han llegado los 9 renos");
			}
			mutex.release();
			
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
	}
}
