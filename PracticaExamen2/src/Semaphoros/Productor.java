package Semaphoros;

import java.util.concurrent.Semaphore;

public class Productor extends Thread{
	Semaphore mutex;
	Semaphore productor;
	String nombre;
	String[] Productos = new String[4];
	Buffer datos;
	Semaphore total;
	public Productor(Semaphore mutex, Semaphore productor, String nombre, Buffer datos, Semaphore total) {
		this.mutex = mutex;
		this.productor = productor;
		this.nombre = nombre;
		this.Productos = Productos;
		this.datos = datos;
		this.total = total;
	}
	public void run() {
		for(int i = 0; i<10; i++)
		{
		try {
			Thread.sleep(1000);
			productor.release(3);
			total.acquire();
			mutex.acquire();
			datos.ProducirTotal(4);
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
