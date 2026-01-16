package Monitor;

public class Gestir {
	
	public static void main(String[]args) {
		Buffer bf = new Buffer();
		Productor pr = new Productor(bf);
		Consumidor cr = new Consumidor(bf);
		
		pr.start();
		cr.start();
	}
}
