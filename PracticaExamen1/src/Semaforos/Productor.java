package Semaforos;

import java.util.concurrent.Semaphore;

public class Productor extends Thread{
	Semaphore mutex;
	BufferSincronizado bf;
	int elementoProducido;
	Semaphore elemento;
	public Productor(BufferSincronizado bf, Semaphore mutex, int elementoProducido, Semaphore elemento) {
		this.bf=bf;
		this.mutex = mutex;
		this.elementoProducido = elementoProducido;
		this.elemento = elemento;
	}
	public void run() {
		try {
	
			for(int i = 0; i<5; i++) {
			Thread.sleep(100);
			mutex.acquire();
			elemento.release(elementoProducido);
			System.out.println("-------------Se ha producido " + elementoProducido + " -------------------------");
			bf.ProducirElemento(elementoProducido);
			mutex.release();
			//notifyAll();
			}
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
}
