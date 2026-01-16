package PraticaRunnable;

public class RunnableUno implements Runnable{

	int area;
	String nombre;
	BufferCompartido datos;
	public RunnableUno(int area, BufferCompartido datos, String nombre) {
		this.area = area;
		this.datos = datos;
		this.nombre = nombre;
	}	

	public void run() {
		datos.CalcularSumatorio(area);
		System.err.println("El nombre del hilo " + nombre + " tiene el area " + area + " y el sumatorio da " + datos.getSumatorio());
		
	}

}
