package AparcamientoPropio;

import java.util.concurrent.Semaphore;

public class aparcamiento implements aparcamiento_buffer{
	
	int capacidad_total;
	int capacidad_inicial;
	Semaphore semEspacio;
	Semaphore mutex;
	String nombre;
	public void aparcamiento(int total, int inical) {
		
		capacidad_total = total;
		capacidad_inicial = inical;
		
	}
	
	public void entra(String nombre) {
		this.nombre=nombre;
		capacidad_total++;
		System.out.println( nombre +" entro, hay dentro "   +capacidad_total);
	}
	
	public void salir(String nombre) {
		this.nombre=nombre;
		System.out.println( nombre +" salió");
		capacidad_total--;
		//System.out.println("Resta uno a la capacidad actual del parking = " +capacidad_total);
	}
	
	public int capacidad_actual() {
		
		return capacidad_total;
		
	}

}
