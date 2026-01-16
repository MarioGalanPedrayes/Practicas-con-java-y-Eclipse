package Runabl;

import Hilos.Cliente;

public class Cajera implements Runnable{

	String [] productos;
	Runabl.Cliente cliente;
	String nombre;
	public Cajera(Runabl.Cliente cliente, String [] productos, String nombre) {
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
