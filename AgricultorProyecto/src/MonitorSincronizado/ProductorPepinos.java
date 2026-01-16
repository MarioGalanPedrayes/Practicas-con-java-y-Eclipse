package MonitorSincronizado;

public class ProductorPepinos extends Thread {
	private Bufer ubicacionCompartida;
	private int pepinosARecoger;
	private int pepinosRecogidos = 0;
	public ProductorPepinos(Bufer ubicacionCompartida, int pepinosARecoger) {
		super( "ProductorPepinos" );
		this.pepinosARecoger = pepinosARecoger;
		
		this.ubicacionCompartida = ubicacionCompartida;
	}
	
	public void run() {
		while(pepinosARecoger != pepinosRecogidos) { //Mientras no haya recogido los pepinos que quiero:
			ubicacionCompartida.producirPepinos(pepinosARecoger);
			pepinosRecogidos++;
			try {
				Thread.sleep(( int ) ( Math.random() * 1000 ) );
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
	}

}
