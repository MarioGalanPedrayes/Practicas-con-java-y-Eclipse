package MonitorEjemplo;
// recoge los valores de 1 a 5 en ubicacionCompartida.
public class Consumidor extends Thread {
	private Bufer ubicacionCompartida; // referencia al objeto compartido
	// constructor
	int suma;
	public Consumidor( Bufer compartido )
	{
		super( "Consumidor" );
				ubicacionCompartida = compartido;
	}
	// recoge valores de 1 a 4 en ubicacionCompartida
	public void run()
	{
		for ( int cuenta = 1; cuenta <= 4; cuenta++ ) {
			// estar inactivo de 0 a 3 segundos y luego colocar valor en Bufer
			try {
				Thread.sleep( ( int ) ( Math.random() * 3001 ) );
				suma+=ubicacionCompartida.obtener();
			} catch ( InterruptedException excepcion ) { }
		} 	
	} // fin del método run
} // fin de la clase Consumidor
