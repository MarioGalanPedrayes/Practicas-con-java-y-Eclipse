package AparcamientoPropio;

import java.util.concurrent.Semaphore;

public class gestor_aparcamiento {
	public static void main(String[]args) {
		
		Semaphore mutex = new Semaphore(1);
		Semaphore semEspacio = new Semaphore(50);
		Semaphore barrera = new Semaphore(1);
		String nombre;
		aparcamiento parking = new aparcamiento();
		
		

		for(int i=0; i<250;i++) {
			//System.out.println("Esta es la iteracion " + i);
			(new coche("Coche " + i,mutex, parking, semEspacio)).start();
			
			
			
		}
		
	}
}
