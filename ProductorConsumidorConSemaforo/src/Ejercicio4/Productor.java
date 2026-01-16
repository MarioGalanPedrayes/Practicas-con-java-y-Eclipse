package Ejercicio4;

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
		
		
		try {
			semaforo_productor.acquire();
		//	System.out.println("Hallegado");
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		//ubicacionCompartida.establecer(numero_aleatorio);
		
		if(ubicacionCompartida.obtener() == 0){
			int numero_sumado = (int) (ubicacionCompartida.obtener() + 2);
			ubicacionCompartida.establecer(numero_sumado);
			semaforo_productor.release();
		}
		else {
			semaforo_consumidor.release();
		}
	}

}
