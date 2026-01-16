package PruebaOtroSemaforo;

import java.util.concurrent.Semaphore;

public class Consumidor extends Thread{
	
	Semaphore mutex;
	Semaphore proElemento;
	Semaphore coElemento;
	public Consumidor(Semaphore mutex, Semaphore proElemento, Semaphore coElemento) {
		this.mutex=mutex;
		this.proElemento=proElemento;
		this.coElemento=coElemento;
	}
	public void run() {
		
		try {
			while(true) {
			
			
			
			//coElemento.release();
			proElemento.acquire();
			mutex.acquire();
			System.err.println("Se ha consumidor");
			mutex.release();
			}
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
}
