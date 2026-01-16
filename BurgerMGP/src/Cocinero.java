import java.util.concurrent.Semaphore;


public class Cocinero extends Thread 
{
	
	private MostradorBurger miMostrador;
	Semaphore semPerrito;
	Semaphore mutex;
	Semaphore semTurno;
	public Cocinero(String nombre, MostradorBurger miMostrador, Semaphore semPerrito, Semaphore mutex, Semaphore semTurno)
	{
		super(nombre);
		this.miMostrador=miMostrador;
		this.semPerrito = semPerrito;
		this.mutex = mutex;
		this.semTurno = semTurno;
	}
	
	public void run()
	{
		for(int i = 0 ; i<10 ;i++) {
		try {
			semTurno.acquire();
			semPerrito.release();
			mutex.acquire();
			//System.out.println("El cocinero prepara perrito");
			miMostrador.prepararPerrito();
			mutex.release();
			
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		}
		
	}
}
