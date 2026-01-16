package Monitor;

public class Gestor {

	public static void main(String[]args) {
		Buffer datos = new Buffer();
		Productor pr = new Productor(datos);
		Consumidor cr = new Consumidor(datos);
		pr.start();
		cr.start();
	}
}
