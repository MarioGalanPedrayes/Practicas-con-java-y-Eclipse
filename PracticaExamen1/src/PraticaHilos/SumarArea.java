package PraticaHilos;

public class SumarArea extends Thread{

	int area;
	BufferCompartido datosCompartidos;
	String nombre;
	int sumatorioAreas;
	public SumarArea(int area, BufferCompartido datosCompartidos, String nombre ) {
		this.area = area;
		this.datosCompartidos = datosCompartidos;
		this.nombre=nombre;
	}
	
	public void run() {
		
		datosCompartidos.sumar(area);
		System.err.println("El hilo " + nombre + " ha sumado el area " + area + " y el sumario vale " + datosCompartidos.getSumatorioAreas());
	}
}
