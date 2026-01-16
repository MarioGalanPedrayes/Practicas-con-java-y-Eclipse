// La interfaz Bufer especifica los métodos llamados 
// por el Productor y el Consumidor.
package FiguraGeometrica;

public interface Bufer {

	public void establecer( int valor ); // colocar valor en Bufer
	public int obtener(); // devolver valor de Bufer
}
