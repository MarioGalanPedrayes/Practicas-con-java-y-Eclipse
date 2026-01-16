package Semaphoros;

import java.util.concurrent.Semaphore;

public class Cliente extends Thread{
	Buffer datos;
	Semaphore mutex;
	Semaphore cajeraLibre;
	Semaphore clienteComprando;
	public Cliente(Buffer datos, Semaphore mutex, Semaphore cajeraLibre, Semaphore clienteComprando) {	
		this.datos = datos;
		this.mutex = mutex;
		this.cajeraLibre = cajeraLibre;
		this.clienteComprando=clienteComprando;
	}
	public void run() {
		for(int i = 0; i<20; i++) {
		try {
			Thread.sleep((int)(Math.random()*1000));
			clienteComprando.acquire();
			mutex.acquire();
			datos.clienteComprando();
			mutex.release();
			cajeraLibre.release();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		}
		
	}
}
