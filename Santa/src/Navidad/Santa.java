package Navidad;

import java.util.concurrent.Semaphore;

public class Santa extends Thread{
	Semaphore semSanta;
	Semaphore semElfo;
	Semaphore mutex;
	Semaphore semCabana;
	Semaphore semRenos;
	String nombre;
	ubicacionCompartida uc;
	int i;
	public Santa(Semaphore semSanta, Semaphore semElfo, Semaphore semRenos, Semaphore mutex, Semaphore semCabana, ubicacionCompartida uc) {
		this.semSanta = semSanta;
		this.semElfo = semElfo;
		this.semRenos = semRenos;
		this.mutex = mutex;
		this.semCabana = semCabana;
		this.uc = uc;
	}
	
	public void run() {
		
		while(uc.esFinal!=true) {
			try {
				semElfo.acquire();
				mutex.acquire();
				if(uc.hayReno == true) {
					System.out.println("Se engacha un reno");
					semRenos.acquire();
					uc.setNoHayReno();
				}
				mutex.release();
				if(uc.esFinal!=true) {
				System.out.println("Santa a atendido a los elfos");
				}
				semCabana.release();
				
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		System.out.println("Santa sale");
	}
}
