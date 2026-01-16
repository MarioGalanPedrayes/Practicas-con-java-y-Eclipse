import java.util.concurrent.Semaphore;


public class GestorBurger 
{
	public static void main(String[] args) 
	{
		//el cliente puede empezar porque hay un perrito listo
		//al iniciar
		Semaphore SemCliente = new Semaphore(10,true);
		Semaphore SemCocinero = new Semaphore(0);
		//hay 3 mesas en el local
		Semaphore SemMesas = new Semaphore(3,true);
		//hay 2 fregaderos en el local
		Semaphore SemFregadero = new Semaphore(2,true);
		//excusión mutua
		Semaphore mutex = new Semaphore(1);
		
		MostradorBurger miMostrador=new MostradorBurger(10);
		//crea hilo cocinero
		Cocinero miCocinero=new Cocinero("Cocinero",miMostrador,SemCliente,SemCocinero,mutex);
		
		miCocinero.start();
		//los clientes llegan en intervalos de no mas de 50 msg.
		for(int i=1;i<=10;i++)
		{
			try 
			{
				Thread.sleep((int)(Math.random()*50));
			} 
			catch (InterruptedException e) 
			{
				e.printStackTrace();
			}
			
			(new Cliente("Cliente"+i,miMostrador,SemCliente,SemCocinero,SemMesas,SemFregadero,mutex)).start();
		}
	}
}
