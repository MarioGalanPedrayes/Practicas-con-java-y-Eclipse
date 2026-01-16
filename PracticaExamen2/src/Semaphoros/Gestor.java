package Semaphoros;

import java.util.concurrent.Semaphore;

public class Gestor {

	public static void main(String[]args) {
		
		Semaphore mutex = new Semaphore(1);
		Semaphore productor = new Semaphore(3);
		Semaphore total = new Semaphore(1200);
		Buffer datos = new Buffer(20);
		Productor pr = new Productor(mutex, productor, "Productor", datos, total);
		Consumidor co1 = new Consumidor(mutex, productor, "Consumidor 1", 1 , datos, total);
		Consumidor co2 = new Consumidor(mutex, productor, "Consumidor 1", 1 , datos, total);
		
		pr.start();
		co1.start();
		co2.start();
	
		try {
			pr.join();
			co1.join();
			co2.join();
			System.out.println("Finalizado, el total es " + datos.getTotal());
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
}
