import java.util.concurrent.Semaphore;


public class Coche extends Thread 
{
	Semaphore mutex, barrera, cartel;
	Parking parking;
	private String nombre;
	
	public Coche (String nombre, Parking parking, Semaphore mutex, Semaphore barrera, Semaphore cartel)
	{
        this.nombre=nombre;   	
		this.mutex = mutex;
		this.barrera = barrera;
		this.cartel = cartel;
		this.parking = parking;
	}
	
	public void run ()
	{
		try {	
			//se ocupa una plaza del parking (resta un permiso del cartel)
			barrera.acquire(1);
			//se cierra el mutex (solo un permiso (0-1))
			mutex.acquire();
			//aparcao! (incrementa en un el numero de coches en el parking)
			parking.entrar(nombre);
			//si el parking está lleno se despierta el hilo cartel
			if (parking.CochesAparcaos()==parking.capacidad()) cartel.release();
			//se abre el mutex (un coche dentro, pueden entrar más (el coche paso la sección critica))
			mutex.release();
			//el coche aparcao se queda no más de 2500 msg
			sleep((int)(Math.random()*2500));
			//una vez deja de dormir, se cierra el mutex (entrada sección critica)
			mutex.acquire();
			//Deja su plaza
			parking.salir(nombre);
			// si es el primero que sale estando lleno el parking 
			//avisa al cartel para que se apague
			if (parking.CochesAparcaos()==(parking.capacidad()-1)) cartel.release();
			//Se abre el mutex (ya salió de la sección crítica, pueden entrar otros)
			mutex.release();
			//Sale del aparcamiento (se da otra vez el permiso que deja al salir)
			barrera.release(1);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
}

	