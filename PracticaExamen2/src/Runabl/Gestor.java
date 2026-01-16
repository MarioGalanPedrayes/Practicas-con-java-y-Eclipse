package Runabl;

public class Gestor {

	public static void main(String[]args) {
		
		Runabl.Cliente cl = new Cliente("Juan", "Lopez");
		Cliente cl2 = new Cliente("Luis", "Álvarez");
		
		String [] productos = new String[4];
		productos[0] = "Comida";
		productos[1] = "Comida1";
		productos[2] = "Comida2";
		productos[3] = "Comida3";
		
		Cajera cj = new Cajera(cl, productos, "Amelia");
		Thread hilo = new Thread(cj);
		hilo.start();
		/*Cajera cj2 = new Cajera(cl2, productos, "Juana");
		
		cj.start();
		cj2.start();*/
	}
}
