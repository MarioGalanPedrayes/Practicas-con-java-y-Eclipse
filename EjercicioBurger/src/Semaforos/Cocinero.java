package Semaforos;

import java.util.concurrent.Semaphore;

public class Cocinero extends Thread{

	Semaphore semCocinero;
	Semaphore mutex;
	MostradorCompartido ubicacionCompartida;
	
	public Cocinero(Semaphore semCocinero, Semaphore mutex, MostradorCompartido ubicacionCompartida) {
		this.semCocinero = semCocinero;
		this.mutex = mutex;
		this.ubicacionCompartida = ubicacionCompartida;
	}
	
	public void run() {
		while(true) {
		
		try {
			Thread.sleep(1000);
			
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		semCocinero.release();
		System.out.println("Cocinero");
		}
	}
}
