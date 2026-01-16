package HilosNoSincronizados;

public class ProductorMelones extends Thread{
	Bufer ubicacionCompartida;
	int melonesARecoger;
	public ProductorMelones(Bufer ubicacionCompartida, int melonesARecoger) {
		this.ubicacionCompartida = ubicacionCompartida;
		this.melonesARecoger = melonesARecoger;
	}
	
	public void run() {
		
		ubicacionCompartida.producirMelones(melonesARecoger);

	}
}
