package Monitor;

public class Buffer {

	Boolean consumir = false;
	int elemento = 0;
	public Buffer() {
		
	}
	
	public synchronized void Consumir(int Consumir) {
		//System.out.println("Ha llamado a consumir");
		while(consumir==false) {
			try {
				wait();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		//System.out.println("Ha llegado a consumir");
		elemento-=Consumir;
		System.err.println("Se ha consumido un elemento, quedan " + elemento + " elementos restantes");
		if(elemento == 0) {
			//System.out.println("Ha entrado en el if de Consumir");
			consumir = false;
			notifyAll();
		}
	}
	public synchronized void Producir(int Producir) {
		while(consumir==true) {
			try {
				wait();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		}
		elemento+= Producir;
		System.err.println("Se ha producido un elemento, quedan " + elemento + " elementos restantes");
		
		if(elemento == 2) {
			
			consumir = true;
			//System.out.println("Ha entrado en el if de producir, consumir vale " + consumir);
			notifyAll();
		}
	
	}
}
