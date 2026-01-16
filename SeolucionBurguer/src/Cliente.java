import java.util.concurrent.Semaphore;


public class Cliente extends Thread
{
	private Semaphore SemCliente, SemCocinero, SemMesas, SemFregadero, mutex;
	private MostradorBurger miMostrador;
	
	public Cliente(String nombre, MostradorBurger miMostrador, Semaphore SemCliente, Semaphore SemCocinero, Semaphore SemMesas, Semaphore SemFregadero, Semaphore mutex)
	{
		super(nombre);
		this.miMostrador=miMostrador;
		this.SemCliente=SemCliente;
		this.SemCocinero=SemCocinero;
		this.SemMesas=SemMesas;
		this.SemFregadero=SemFregadero;
		this.mutex=mutex;
	}
	
	public void run()
	{
		try 
		{
			System.out.println(getName()+" llega a la cola.");
			
			//busca una mesa libre
			SemMesas.acquire();
			//solo cuando haya una mesa libre coge el perrito
			//coge un permiso de cliente 
			SemCliente.acquire();
			//accediendo a la seccion crítica
			mutex.acquire();
			System.out.println(getName()+" coge un perrito.");
			miMostrador.cogerPerrito();
			//suelta la seccion crítica
			mutex.release();
			//ahora avisa al cocinero para que haga el sgte perrito
			SemCocinero.release();
			
            //come tranquilamente en el perrito. Tiene la mesa cogida 
			System.out.println(getName()+" se sienta a comer.");
			sleep((int)(Math.random()*700));
			//cuando acaba sulta la mesa
			SemMesas.release();
			//espera que haya un fregadero libre
			SemFregadero.acquire();
			//lava la bandeja
			System.out.println(getName()+" lava la bandeja.");
			sleep((int)(Math.random()*400));
			//suelta el fregadero y se va
			SemFregadero.release();
			
			System.out.println(getName()+" terminó.");
		} 
		catch (InterruptedException e) 
		{
			e.printStackTrace();
		}
		
	}
}
