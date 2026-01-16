package Hilos;

public class Cajera extends Thread{

	String [] productos;
	Cliente cliente;
	String nombre;
	public Cajera(Cliente cliente, String [] productos, String nombre) {
		this.productos = productos;
		this.cliente = cliente;
		this.nombre = nombre;
	}
	public  void run() {
		
		for(int i = 0; i < productos.length; i++) {
			System.out.println("La cajera " + nombre + " esta atendiendo al cliente " + cliente.getNombre() + " " + cliente.getApellido() + " que ha comprado " + productos[i]);
		}
		
	}
}
