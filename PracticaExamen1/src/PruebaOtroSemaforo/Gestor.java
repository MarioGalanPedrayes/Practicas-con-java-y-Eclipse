package PruebaOtroSemaforo;

import java.util.concurrent.Semaphore;

public class Gestor {

	public static void main(String[]args) {
		
		Semaphore mutex = new Semaphore(1);
		Semaphore proElemento= new Semaphore(0);
		Semaphore coElemento= new Semaphore(1);
		
		Productor pr = new Productor(mutex, proElemento, coElemento);
		Consumidor cr = new Consumidor(mutex, proElemento, coElemento);
		
		pr.start();
		cr.start();
		
	}
}
