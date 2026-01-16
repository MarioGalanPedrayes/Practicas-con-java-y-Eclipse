package HilosYSemaforos;

import java.util.concurrent.Semaphore;

public class ProductorPepinos extends Thread {
	Bufer ubicacionCompartida;
	int pepinosIniciales;
	Semaphore pepinos;
	Semaphore mutex;
	boolean finalizar;
	int contadorPepinos = 0;
	public ProductorPepinos(Semaphore mutex, Semaphore pepinos, int pepinosIniciales, boolean finalizar, Bufer ubicacionCompartida) {
		this.pepinos = pepinos;
		this.mutex = mutex;
		this.finalizar = finalizar;
		this.pepinosIniciales = pepinosIniciales;
		this.ubicacionCompartida = ubicacionCompartida;
	}
	
	public void run() {
		
		try {
			
			
			while(!ubicacionCompartida.fin()) { //Mientras el agricultor quiera seguir mirando
				//Ponemos a dormir el hilo para poder ir leyendo los resultados
				Thread.sleep((long) (Math.random()*1000));
				mutex.acquire();
				ubicacionCompartida.producirPepinos(pepinos);
				contadorPepinos++;
				//¿Cuantos pepinos hemos producido en total?
				System.out.println("Se han producido " + contadorPepinos + " pepinos"); 
				mutex.release();
			}
			
			
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}

}
