package Semaphoros;

import java.util.concurrent.Semaphore;

public class Cajera extends Thread{
	Cliente cliente;
	Buffer datos;
	String nombre;
	Semaphore mutex;
	Semaphore cajeraLibre;
	Semaphore clienteComprando;
	public Cajera(Buffer datos, String nombre, Cliente cliente, Semaphore mutex, Semaphore cajeraLibre,Semaphore clienteComprando) {
		this.nombre=nombre;
		this.datos=datos;
		this.cliente=cliente;
		this.mutex = mutex;
		this.cajeraLibre = cajeraLibre;
		this.clienteComprando=clienteComprando;
	}
	public void run() {
		for(int i = 0; i<20; i++) {
		try {
			cajeraLibre.acquire();
			mutex.acquire();
			datos.recibeProductos();
			datos.procesadaCompra();
			mutex.release();
			clienteComprando.release();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		}
		
	}
}
