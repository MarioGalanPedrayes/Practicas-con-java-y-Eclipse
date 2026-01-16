package Semaforos;

import java.util.concurrent.Semaphore;

public class Cliente extends Thread{
	Semaphore semCocinero;
	Semaphore mutex;
	MostradorCompartido ubicacionCompartida;
	
	public Cliente(Semaphore semCocinero, Semaphore mutex, MostradorCompartido ubicacionCompartida) {
		this.semCocinero = semCocinero;
		this.mutex = mutex;
		this.ubicacionCompartida = ubicacionCompartida;
	}
	public void run() {
		
		for(int i = 0; i<10; i++) {
			
		try {
			Thread.sleep((int)(Math.random()*50));
			mutex.acquire();
			ubicacionCompartida.mensaje("Cliente " + i + " llega a la cola");
			mutex.release();
			semCocinero.acquire();
			mutex.acquire();
			ubicacionCompartida.cogerPerrito();
			mutex.release();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	
		System.out.println("Cliente");
		}
	}
}

