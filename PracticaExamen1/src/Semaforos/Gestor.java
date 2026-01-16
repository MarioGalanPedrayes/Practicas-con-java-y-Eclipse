package Semaforos;

import java.util.concurrent.Semaphore;

public class Gestor {

	public static void main(String[]args) {
		
		BufferSincronizado bf = new BufferSincronizado();
		bf.darValor(10);
		Semaphore elemento = new Semaphore(2);
		Semaphore mutex = new Semaphore(1);
		
		Productor  pr = new Productor(bf,mutex,2, elemento);
		Consumidor  cr = new Consumidor(bf,mutex,2, elemento);
		cr.start();
		pr.start();
		
	}
}

