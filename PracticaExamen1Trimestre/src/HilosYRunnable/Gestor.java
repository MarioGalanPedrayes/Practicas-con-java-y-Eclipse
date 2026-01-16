package HilosYRunnable;

public class Gestor {
	
	public static void main(String[]args) {
		
		Hilo hl = new Hilo();
		
		ClaseRunnable cr = new ClaseRunnable();
		
		Thread hola = new Thread(cr);
		
		hola.start();
		hl.start();
		
		
	}

}
