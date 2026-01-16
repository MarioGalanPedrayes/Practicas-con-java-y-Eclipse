package Ejercicio4;

import java.util.concurrent.Semaphore;

public class ProductorConsumidor {
	
	public static void main(String[]args) {
		
		Bufer ubicacionCompartida = new BuferNoSincronizado();
		
		// crear objetos productor y consumidor
		Semaphore semaforo_productor = new Semaphore(1);
		Semaphore semaforo_consumidor = new Semaphore(0);
		
		Productor productor1 = new Productor( ubicacionCompartida,semaforo_productor, semaforo_consumidor);
		Productor productor2 = new Productor( ubicacionCompartida,semaforo_productor, semaforo_consumidor);
		Productor productor3 = new Productor( ubicacionCompartida,semaforo_productor, semaforo_consumidor);
		Productor productor4 = new Productor( ubicacionCompartida,semaforo_productor, semaforo_consumidor);
		
		Consumidor consumidor1 = new Consumidor( ubicacionCompartida,semaforo_productor, semaforo_consumidor ); 
		Consumidor consumidor2 = new Consumidor( ubicacionCompartida,semaforo_productor, semaforo_consumidor );
		Consumidor consumidor3 = new Consumidor( ubicacionCompartida,semaforo_productor, semaforo_consumidor );
		Consumidor consumidor4 = new Consumidor( ubicacionCompartida,semaforo_productor, semaforo_consumidor );
		
		productor1.start(); // iniciar subproceso productor 
		productor2.start();
		productor3.start();
		productor4.start();
		consumidor1.start();
		consumidor2.start();
		consumidor3.start();
		consumidor4.start();
	}

}
