package Ejercicio1;

import java.util.concurrent.Semaphore;

public class Productor extends Thread{
	
	private Bufer ubicacionCompartida; // referencia al objeto compartido
	private Semaphore semaforo_productor;
	private Semaphore semaforo_consumidor;
	
	public Productor( Bufer compartido, Semaphore semaforo_productor, Semaphore semaforo_consumidor ) {
		super( "Productor" );
		ubicacionCompartida = compartido;
		this.semaforo_productor = semaforo_productor;
		this.semaforo_consumidor = semaforo_consumidor;}
	
	public void run(){
		int numero_aleatorio = (int) (Math.random()*4+1);
		
		try {
			semaforo_productor.acquire();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		ubicacionCompartida.establecer(numero_aleatorio);
		
		
		semaforo_consumidor.release();
	}

}
