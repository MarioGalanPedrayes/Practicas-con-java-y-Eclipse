import java.util.concurrent.Semaphore;

public class Cartel extends Thread {
	Parking parking;
	Semaphore miCartel, mutex;
	
	public Cartel(Parking parking, Semaphore micartel, Semaphore mutex)
	{
		this.parking = parking;
		this.miCartel= micartel;
		this.mutex= mutex;
	}
	
	public void run()
	{
		//para 250 coches 
		while (parking.CochesTotales()<250)
		{
			
				try {
					//espera a que alguien lo despierte y le de 
					//un permiso. Lo hará el coche que llega 
					//y llene el parking. 
					//y también el primero que salga cuando 
					//este lleno el parking
					miCartel.acquire();
					System.out.println("El cartel COMPLETO se ha encendido!");
					miCartel.acquire();
					System.out.println("El cartel COMPLETO se ha apagado!");
					
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
				
		}	
		System.out.println("Todos los procesos han terminado");
	}
}
