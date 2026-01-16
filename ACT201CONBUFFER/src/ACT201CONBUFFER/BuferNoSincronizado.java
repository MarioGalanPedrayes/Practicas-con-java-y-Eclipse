// BuferNoSincronizado representa a un solo entero compartido.
package ACT201CONBUFFER;

public class BuferNoSincronizado implements Bufer {

	private int bufer = 0; // compartido por los subprocesos productor y consumidor
	//int sumatorio = 0;
	// colocar valor en bufer
	public void establecer( int valor ) {
	
		//System.err.println( Thread.currentThread().getName() + " escribe " + valor );
		System.out.println("El valor de un área individual es " + valor);
		bufer += valor;
		//sumatorio += bufer;
		//System.err.println( "El valor sumatorio es " + sumatorio );
	}
	
	// devolver valor de bufer 
	public int obtener(){
		
		System.err.println("El valor del area total es " + bufer);
		return bufer;
	}
}
