package Semaphoros;

import java.util.concurrent.Semaphore;

public class Consumidor  extends Thread{
	Semaphore mutex;
	Semaphore productor;
	String nombre;
	Buffer datos;
	Semaphore total;
	int aConsumir;
	public Consumidor(Semaphore mutex, Semaphore productor, String nombre, int aConsumir, Buffer datos, Semaphore total) {
		this.mutex = mutex;
		this.productor = productor;
		this.nombre = nombre;
		this.datos = datos;
		this.total = total;
		this.aConsumir = aConsumir;
	}
	public void run() {
		for(int i = 0; i<10; i++)
		{		try {
			
			productor.acquire(aConsumir);
			total.acquire();
			mutex.acquire();
			datos.ConsumirTotal(aConsumir);
			datos.setContador();
			System.err.println(datos.getContador());
			mutex.release();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		}	
	}
	
}
