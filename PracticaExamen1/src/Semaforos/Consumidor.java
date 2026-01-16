package Semaforos;

import java.util.concurrent.Semaphore;

public class Consumidor extends Thread{
	Semaphore mutex;
	BufferSincronizado bf;
	int elementoConsumido;
	Semaphore elemento;
	public Consumidor (BufferSincronizado bf, Semaphore mutex, int elementoConsumido, Semaphore elemento){
		this.bf=bf;
		this.mutex = mutex;
		this.elementoConsumido = elementoConsumido;
		this.elemento = elemento;
	
	}
	public void run() {
		
		try {

			for(int i = 0; i<5; i++) {
			
			Thread.sleep(1000);
			mutex.acquire();
			elemento.acquire(elementoConsumido);
			System.out.println("-------------Se ha consumido " + elementoConsumido + " -------------------------");
			
			bf.ConsumirElemento(elementoConsumido);
			mutex.release(1);
			//notifyAll();
			}	
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
}
