import java.util.concurrent.Semaphore;


public class GestorParking {
	public static void main (String [] args){
		//semaforo exclusion mutua
		Semaphore mutex = new Semaphore(1);
		//semaforo para las plazas de entrada 50 plazas
		Semaphore barrera = new Semaphore(50);
		//semaforo cartel. sin permisos, tiene que ser despertado
		//por un hilo coche
		Semaphore semCartel = new Semaphore(0);
		//capacidad =50, coches iniciales =0
		Parking parking = new Parking(50, 0);
		//hilo del cartel
		Cartel miCartel = new Cartel(parking,semCartel,mutex);
		miCartel.start();
		//crea los 250 hilos de tipo coche con un intervalo
		for(int i = 1; i<=250; i++)
		{
			//se duerme 50 como mucho
			try {
				Thread.sleep((int)(Math.random()*50));
			} catch (InterruptedException e) {
				
				e.printStackTrace();
			}	
			//se crea un coche y empieza, de esta forma no se "pisan" los coches al entrar en "start()"
			(new Coche ("Coche" + i, parking, mutex, barrera,semCartel)).start();
		}
	}
}

