package PrimerMonitor;

public class Ejemplo extends Thread{
	
	private Monitor ubicacionCompartida;
	private String nombre;
	private int tiempoEspera;
	private int numero;
	private String numero_par;
	public Ejemplo( Monitor ubicacionCompartida, String nombre, int tiempoEspera) {
		this.ubicacionCompartida = ubicacionCompartida;
		this.nombre = nombre;
		this.tiempoEspera = tiempoEspera;
		
	}
	
	public void run() {
		System.out.println("Ha comenzado el hilo " + nombre);
		numero = ubicacionCompartida.cogerNumero();
		numero_par = ubicacionCompartida.esPar(numero);
		//sleep((int)(Math.random()*1000));
		
		System.out.println("El hilo " + nombre + " ha cogido el número " + numero + " y " + numero_par + " es par");
		
		
	}

}
