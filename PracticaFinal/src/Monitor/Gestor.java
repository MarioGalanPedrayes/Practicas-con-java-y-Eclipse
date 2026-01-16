package Monitor;

public class Gestor {
	public static void main(String[]args) {
		
		Buffer ubicacion = new Buffer();
		Abogado ab = new Abogado("Abogado Juan", 8 , ubicacion);
		Juez j = new Juez("Juez Luisa", 8 , ubicacion);
		
		ab.start();
		j.start();
	}
}
