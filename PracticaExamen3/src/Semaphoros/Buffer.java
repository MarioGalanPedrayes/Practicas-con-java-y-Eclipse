package Semaphoros;

public class Buffer {
	String [] productos = new String[4];
	public Buffer(String [] productos) {
		this.productos = productos;
	}
	/*public void comprarProductos(String [] productos) {
		System.out.println("El cliente ha cogido los productos");
		this.productos = productos;
	}*/
	public void clienteComprando() {
		System.out.println("El cliente ha comprado y va hacia la cinta");
	}
	public void recibeProductos() {
		System.out.println("El cliente ha dejado las cosas en la cinta y la cajera los procesa");
		
	}
	
	public void procesadaCompra() {
		System.out.println("Se ha pagado");
	}
}
