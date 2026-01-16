package HilosNoSincronizados;

public class ProductorPepinos extends Thread{
	Bufer ubicacionCompartida;
	int pepinosARecoger;
	public ProductorPepinos(Bufer ubicacionCompartida, int pepinosARecoger) {
		this.ubicacionCompartida = ubicacionCompartida;
		this.pepinosARecoger = pepinosARecoger;
	}
	
	public void run() {
		
		ubicacionCompartida.producirPepinos(pepinosARecoger);
	}

}
