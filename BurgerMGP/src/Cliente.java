import java.util.concurrent.Semaphore;


public class Cliente extends Thread
{
	
	private MostradorBurger miMostrador;
	Semaphore semPerrito;
	Semaphore mutex;
	Semaphore semMesa;
	Semaphore semFregadero;
	Semaphore semTurno;;
	public Cliente(String nombre, MostradorBurger miMostrador, Semaphore semPerrito, Semaphore mutex, Semaphore semMesa, Semaphore semFregadero, Semaphore semTurno )
	{
		super(nombre);
		this.miMostrador=miMostrador;
		this.semPerrito = semPerrito;
		this.mutex = mutex;
		this.semMesa = semMesa;
		this.semFregadero = semFregadero;
		this.semTurno = semTurno;
	}
	
	public void run()
	{
		try {
			
			System.out.println("El " + getName() +" llega a la cola");
			semPerrito.acquire();
			semTurno.release();
			mutex.acquire();
			miMostrador.cogerPerrito();
			System.out.println("El " + getName() +" coge el perrito");
			mutex.release();
			
			
			semMesa.acquire(1); //El cliente se sienta en una mesa
			System.out.println("El " +getName()+" se sienta a comer");
			
			Thread.sleep((int)(Math.random()*700)); //El cliente come
			
			
			
			semFregadero.acquire(1); //El cliente friega su bandeja
			System.out.println("El " + getName() + " lava su bandeja");
			semMesa.release(1); //El cliente se levanta de la mesa
			
			Thread.sleep((int)(Math.random()*400)); //El cliente esta lavando
			
			System.err.println("El " + getName() + " termino");
			semFregadero.release(1); //El clienbte acaba de lavar
			
			
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
