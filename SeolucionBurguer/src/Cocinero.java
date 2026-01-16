	import java.util.concurrent.Semaphore;


public class Cocinero extends Thread 
{
	private Semaphore SemCliente, SemCocinero, mutex;
	private MostradorBurger miMostrador;
	
	public Cocinero(String nombre, MostradorBurger miMostrador, Semaphore SemCliente, Semaphore SemCocinero, Semaphore mutex)
	{
		super(nombre);
		this.miMostrador=miMostrador;
		this.SemCliente=SemCliente;
		this.SemCocinero=SemCocinero;
		this.mutex=mutex;
	}
	
	public void run()
	{
		try 
		{
			//hasta 10 perritos 
			while(miMostrador.TotalPerritos()<10)
			{
				//espera hasta que un cliente lo despierte 
				SemCocinero.acquire();
				//hace el perrito. EL sleep no va nunca en la seccion 
				//critica 
				sleep((int)(Math.random()*300));
				mutex.acquire();
				miMostrador.prepararPerrito();
				mutex.release();
				//avisa al cliente de que el perrito est� listo
				SemCliente.release();
			}
		} 
		catch (InterruptedException e) 
		{
			e.printStackTrace();
		}
		
	}
}
