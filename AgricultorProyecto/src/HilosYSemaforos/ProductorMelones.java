package HilosYSemaforos;

import java.util.concurrent.Semaphore;


public class ProductorMelones extends Thread {
	Bufer ubicacionCompartida;
	
	Semaphore melones;
	Semaphore mutex;
	boolean finalizar;
	int contadorMelones = 0;
	public ProductorMelones(Semaphore mutex, Semaphore melones, boolean finalizar, Bufer ubicacionCompartida) {
		this.melones = melones;
		this.mutex = mutex;
		this.finalizar = finalizar;
		this.ubicacionCompartida = ubicacionCompartida;
	}
	
	public void run() {
		
		try {
			
			while(!ubicacionCompartida.fin()) { //Mientras el agricultor quiera seguir mirando
//				Ponemos a dormir el hilo para poder ir leyendo los resultados
				Thread.sleep((long) (Math.random()*10000));
				mutex.acquire();
				ubicacionCompartida.producirMelones(melones);
				contadorMelones++;
				//¿Cuantos melones hemos producido en total?
				System.out.println("Se han producido " + contadorMelones + " melones"); 
				mutex.release();
			}
			
			
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}

		
}
