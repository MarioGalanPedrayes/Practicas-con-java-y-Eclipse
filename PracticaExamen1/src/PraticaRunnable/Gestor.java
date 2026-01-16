package PraticaRunnable;

public class Gestor {
	
	public static void main(String[]args) {
		BufferCompartido datos = new BufferCompartido();
		for(int i = 0; i<5;i++) {
		Thread rl = new Thread(new RunnableUno(1,datos,"HiloNº"+i));
		rl.start();
		}
		
		System.out.println("El valor final del sumatorio es " + datos.getSumatorio());
	}

}
