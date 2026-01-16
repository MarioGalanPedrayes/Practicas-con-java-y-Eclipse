package MonitorSincronizado;

public class ProductorMelones extends Thread {
	private Bufer ubicacionCompartida;
	private int melonesARecoger;
	private int melonesRecogidos = 0;
	public ProductorMelones(Bufer ubicacionCompartida, int melonesARecoger) {
		super( "ProductorMelones" );
		this.melonesARecoger = melonesARecoger;
		
		this.ubicacionCompartida = ubicacionCompartida;
	}
	
	public void run() {
		while(melonesARecoger != melonesRecogidos) { //Mientras no se hayan recogido los melones que queremos recoger como máximo
			
			ubicacionCompartida.producirMelones(melonesARecoger);
			melonesRecogidos++;
			try {
				Thread.sleep(( int ) ( Math.random() * 2000 ) );
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
	}

}
