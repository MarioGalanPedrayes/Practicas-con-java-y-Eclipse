import java.util.concurrent.Semaphore;


public class GestorBurger 
{
	public static void main(String[] args) 
	{
		
		
		MostradorBurger miMostrador=new MostradorBurger(10);
		//crea hilo cocinero
		
		Semaphore semPerrito = new Semaphore(1); //Semafoto inicializado a 1 para que el perrito este preparado
		Semaphore mutex = new Semaphore(1);
		Semaphore semMesa = new Semaphore(3);
		Semaphore semFregadero = new Semaphore(2);
		Semaphore semTurno = new Semaphore(0);
		Cocinero miCocinero=new Cocinero("Cocinero",miMostrador, semPerrito, mutex, semTurno );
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
			
			(new Cliente("Cliente "+i,miMostrador, semPerrito, mutex, semMesa, semFregadero, semTurno)).start();
		}
	}
}
