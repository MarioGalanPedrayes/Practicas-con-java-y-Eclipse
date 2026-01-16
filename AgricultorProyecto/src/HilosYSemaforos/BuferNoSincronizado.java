package HilosYSemaforos;

import java.util.concurrent.Semaphore;

public class BuferNoSincronizado implements Bufer  {

	boolean finalizar;
//Si comentamos los release, podemos ver como, tras 71 iteraciones, todo parará, porque se habran acabado los pepinos y melones (hay que comentar tambien
	//el bucle que hace que acabe  a las 50 iterraciones
	public void producirMelones(Semaphore melones) { 
		melones.release();
		System.out.println("Se ha producido un melón");
		
	}

	@Override
	public void producirPepinos(Semaphore pepinos) {
		pepinos.release(1);
		System.out.println("Se ha producido un pepino");
	}

	@Override
	public void consumirPepinos(Semaphore pepinos) {
		try {
			pepinos.acquire(1);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("Se ha recogido un pepino");
	}

	@Override
	public void consumirMelones(Semaphore melones) {
		try {
			melones.acquire();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("Se ha recogido un melón");
		
	}

	@Override
	public void acabarIteraciones() { //Cuando quiera acabar, cambio el valor de finalizar a true
		finalizar = true;
		
	}
	
	public boolean fin() { //Devuelvo cuanto vale finalizar 
		return finalizar;
		
	}
}
