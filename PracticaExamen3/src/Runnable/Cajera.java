package Runnable;


public class Cajera implements Runnable{
	
	String nombre;
	int productosRestantes;
	
	public Cajera(String nombre, int productosRestantes) {
		this.nombre = nombre;
		this.productosRestantes = productosRestantes;
		System.err.println("En runable la cajera " + nombre + " ha recibido " + productosRestantes);
	}
	
	public void run() {
		for(int i = 0; i < productosRestantes; i++) {
			
			System.out.println("La cajera " + nombre + ", se han procesado " + i + " productos, quedan " + (productosRestantes-i));
			
		}
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
