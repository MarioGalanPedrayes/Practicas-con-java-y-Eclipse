package RunnableNoSincronizados;

public class ProductorMelones implements Runnable{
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
