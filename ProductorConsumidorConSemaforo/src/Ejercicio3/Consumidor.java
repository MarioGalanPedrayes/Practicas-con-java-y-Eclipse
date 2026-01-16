package Ejercicio3;

import java.util.concurrent.Semaphore;

public class Consumidor extends Thread{
	private Bufer ubicacionCompartida; // referencia al objeto compartido
	private Semaphore semaforo_productor;
	private Semaphore semaforo_consumidor;
	// constructor
	public Consumidor( Bufer compartido, Semaphore semaforo_productor, Semaphore semaforo_consumidor ) {
		super( "Consumidor" );
		ubicacionCompartida = compartido; 
		this.semaforo_productor = semaforo_productor;
		this.semaforo_consumidor = semaforo_consumidor;}
	
	public void run(){
		
		
			
			try {
				semaforo_consumidor.acquire();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				
			}
			System.out.println("El valor de obtener es " + ubicacionCompartida.obtener());
			int nuevo_valor = ubicacionCompartida.obtener()-2;
			ubicacionCompartida.establecer(nuevo_valor);
			semaforo_productor.release();
		
		
	}

}
