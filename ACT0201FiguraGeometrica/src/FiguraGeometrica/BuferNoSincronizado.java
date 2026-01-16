package FiguraGeometrica;
//BuferNoSincronizado representa a un solo entero compartido.
public class BuferNoSincronizado implements Bufer {

	private int bufer = -1; // compartido por los subprocesos productor y consumidor
	
	// colocar valor en bufer
	int sumatorio = 0;
	public void establecer( int valor ) {
	
		sumatorio += valor;
		bufer = sumatorio;
	}
	
	// devolver valor de bufer 
	public int obtener(){
		
		System.err.println( Thread.currentThread().getName() + " El valor total del area es: "+ bufer );
		return bufer;
	}
}
