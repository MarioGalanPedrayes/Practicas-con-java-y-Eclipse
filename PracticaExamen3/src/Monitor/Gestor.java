package Monitor;

public class Gestor {
	public static void main(String[]args) {
		Buffer bf = new Buffer();
		Cliente cl = new Cliente(bf);
		Cajera ca = new Cajera(bf);
		cl.start();
		cl.setName("Juan francisco");
		ca.start();
	}
}
