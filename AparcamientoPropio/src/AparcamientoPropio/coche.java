package AparcamientoPropio;

import java.util.concurrent.Semaphore;

public class coche extends Thread{
	Semaphore mutex;
	Semaphore semEspacio;
	aparcamiento parking;
	String nombre;
	public coche(String nombre,Semaphore mutex, aparcamiento parking, Semaphore semEspacio) {
		this.nombre = nombre;
		this.mutex=mutex;
		this.semEspacio=semEspacio;
		this.parking=parking;
		
	}
	
	public void run() {
		try {
			sleep((int)(Math.random()*50));
			//System.out.println("El coche " + nombre);
			semEspacio.acquire(1); //System.out.println("El semaphoro semEspacio ha sido adquirido por  " + nombre);
			mutex.acquire(); //System.out.println("El semaphoro mutex ha sio adquirido por  " + nombre);
			
			parking.entra(nombre);
			if(parking.capacidad_actual()==50) {
				System.out.println("El cartel COMPLETO se ha encendido!");
				
			}
			
			mutex.release(); //System.out.println("El semaphoro mutex ha sio liberado por  " + nombre);
			
			sleep((int)(Math.random()*2500));
			parking.salir(nombre);
			semEspacio.release(1);// System.out.println("El semaphoro semEspacio ha sido liberado por  " + nombre); 
			 if(parking.capacidad_actual()==49){
				System.out.println("El cartel COMPLETO se ha apagado!");

				
			}
			
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}

}
