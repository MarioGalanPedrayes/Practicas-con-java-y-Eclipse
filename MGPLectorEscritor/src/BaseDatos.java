
public class BaseDatos 
{
	
	boolean hayLector = false;
	boolean hayEscritor = false;
	int lectores = 0;
	//llamdo por los lectores
	public synchronized void leer(int numero)
	{
		while(hayEscritor==true) {
			
			try {
				System.out.println("El lector " + numero + " esta intentando leer");
				wait();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
		System.out.println("Lector " + numero +" entra a leer");
		hayLector=true;
		lectores++;
		notifyAll();
		
	}
	//llamdo por los lectores cuando acaban de leer
	public synchronized void fin_leer(int numero)
	{
		System.out.println("El lector " + numero + " ya ha leído");
		lectores--;
		if(lectores==0) {
		hayLector= false;
		notifyAll();
		}
	}
	//llamado por los escritores cuando intentan escribir
	public synchronized void escribir(int numero)
	{
		while(hayEscritor==true || hayLector==true) {
			try {
				System.out.println("El escritor " + numero + " esta intentando escribir");
				wait();
				
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		System.out.println("El escritor " + numero + " entra a escribir");
		hayEscritor = true;
		notifyAll();
	}
	//llanado escritores cuando acaban de escribir
	public synchronized void fin_escribir(int numero)
	{
		System.out.println("El escritor " + numero + " ya ha escrito");
		hayEscritor = false;
		notifyAll();
	}
	
}
