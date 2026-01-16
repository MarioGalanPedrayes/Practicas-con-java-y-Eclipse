package MonitorSincronizado;

public class ConsumidorAgricultor extends Thread {
	private Bufer ubicacionCompartida;
	private int VueltasADar;
	private int VueltasDadas;
	public ConsumidorAgricultor(Bufer ubicacionCompartida, int VueltasADar) {
		super( "ConsumidorAgricultor" );
		this.VueltasADar = VueltasADar;
		
		this.ubicacionCompartida = ubicacionCompartida;
	}
	
	public void run() {
		
		while(VueltasADar != VueltasDadas) {
			//Puedo comentar este sleep si descomento la condici
			try {
				Thread.sleep(( int ) ( Math.random() * 4000 ) );
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			ubicacionCompartida.recogidaAgricultor();
			VueltasDadas++;
			
		}
		
	}

}