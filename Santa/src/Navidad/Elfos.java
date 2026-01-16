package Navidad;

import java.util.concurrent.Semaphore;

public class Elfos extends Thread{
	Semaphore semSanta;
	Semaphore semElfo;
	Semaphore mutex;
	Semaphore semCabana;
	String nombre;
	ubicacionCompartida uc;
	int i;
	public Elfos(Semaphore semSanta, Semaphore semElfo, Semaphore mutex, Semaphore semCabana, int i, ubicacionCompartida uc) {
		this.semSanta = semSanta;
		this.semElfo = semElfo;
		this.mutex = mutex;
		this.semCabana = semCabana;
		this.i = i;
		this.uc = uc;
	}
	
	public void run() {
		
		try {
			Thread.sleep((int)(Math.random()*50000));
			if(uc.esFinal != true) {
			mutex.acquire();
			uc.setSumElfosTotales();
			
			System.out.println("Ha llegado el elfo numero " + uc.getSumElfosTotales());
		
			if(uc.getSumElfosTotales()%3==0) {
				mutex.release();
				System.out.println("Hay un grupo de 3 elfos que entran a la cabaña");
				semElfo.release();
				semCabana.acquire();
				
			}
			else {
				mutex.release();
			}
			}
			else {
				semElfo.release();
			}
			
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}
}
