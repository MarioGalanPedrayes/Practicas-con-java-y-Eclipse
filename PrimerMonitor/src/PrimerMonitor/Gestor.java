package PrimerMonitor;

public class  Gestor {
	
	public static void main(String[]args) {
		//Bufer compartido por los subprocesos
		Monitor ubicacionCompartida = new Monitor();
		//Array de puertos
		Ejemplo ejemplo1 = new Ejemplo(ubicacionCompartida, "Ejemplo 1", 2000);
		Ejemplo ejemplo2 = new Ejemplo(ubicacionCompartida, "Ejemplo 2", 20);
		
		ejemplo1.start();
		ejemplo2.start();
		
		 try {
			ejemplo1.join();	//¿Ha finalizado el hilo 1?
			ejemplo2.join(); 	//¿Ha finalizado el hilo 2?
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}	
		
		System.out.println("Los hilos han finalizado");
	}

}
