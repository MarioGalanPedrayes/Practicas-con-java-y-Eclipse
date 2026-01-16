package HilosYSemaforos;

import java.util.concurrent.Semaphore;

public class ConsumidorAgricultor extends Thread {
	
	Semaphore pepinos;
	Semaphore melones;
	Semaphore mutex;
	boolean finalizar;
	Bufer ubicacionCompartida;
	int contadorIteraciones = 0;
	public ConsumidorAgricultor(Semaphore mutex, Semaphore pepinos, Semaphore melones, boolean finalizar,Bufer ubicacionCompartida) {
		this.pepinos = pepinos;
		this.mutex = mutex;
		this.melones = melones;
		this.finalizar = finalizar;
		this.ubicacionCompartida = ubicacionCompartida;
	}
	
	public void run() {
		try {
			while(!ubicacionCompartida.fin()) {
				//Ponemos a dormir el hilo para poder ir leyendo los resultados
				Thread.sleep((long) (Math.random()*1000));
				mutex.acquire();
				ubicacionCompartida.consumirPepinos(pepinos);
				//ubicacionCompartida.consumirMelones(melones);
				mutex.release();
				
				//El agricultor dará un número aleatorio de vueltas, o, como máximo, 50
				if(Math.random()*10 == 1 || contadorIteraciones == 50 ) {
					//El agricultor, tras nº aleatorio, o 50 iteracciones, se ha cansado y acaba la jornada de trabajo
					ubicacionCompartida.acabarIteraciones();
				}
				
				contadorIteraciones++;
				//¿Cuantas recogidas ha hecho el agricultor?
				System.out.println("Recogida número " + contadorIteraciones );
			}
			
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}

}
