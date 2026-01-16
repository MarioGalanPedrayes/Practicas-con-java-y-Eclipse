package MGP;

import java.util.concurrent.Semaphore;

public class Gestor{
	
	Semaphore turno;
	public Gestor() {
		turno = new Semaphore(0);
		Servidor servidor = new Servidor(turno);
		servidor.start();
		for(int i = 0; i < 3; i++ ) {
			(new Cliente(turno)).start();
			//System.out.println("Iteracion " + i);
		}
	}
	
	public static void main(String[]args) {
		Gestor main = new Gestor();
	}

}
