package PruebaOtroSemaforo;

import java.util.concurrent.Semaphore;

public class Productor extends Thread{
	Semaphore mutex;
	Semaphore proElemento;
	Semaphore coElemento;
	
	public Productor(Semaphore mutex, Semaphore proElemento, Semaphore coElemento) {
		this.mutex=mutex;
		this.proElemento=proElemento;
		this.coElemento=coElemento;
	}
	public void run() {
		
		try {
			while(true) {
			Thread.sleep(100);
			
			proElemento.release();
			//coElemento.acquire();
			mutex.acquire();
			System.err.println("Se ha producido");
			
			mutex.release();
			}
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
}
