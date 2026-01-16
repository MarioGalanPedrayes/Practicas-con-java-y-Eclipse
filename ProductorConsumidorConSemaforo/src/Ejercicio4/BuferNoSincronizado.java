package Ejercicio4;

public class BuferNoSincronizado  implements Bufer 	{

	private int bufer = 0; // compartido por los subprocesos productor y consumidor
	
	public void establecer( int valor ) {
		
		System.err.println( Thread.currentThread().getName() + " escribe " + valor );
		bufer = valor;
	}
	
	// devolver valor de bufer 
	public int obtener(){
		
		System.err.println( Thread.currentThread().getName() + " lee "+ bufer );
		return bufer;
	}
}
