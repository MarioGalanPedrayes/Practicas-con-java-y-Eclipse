package ACT201CONBUFFER;
//SECCIÓN CRÍTICA
public class ResultadoArea extends Thread {
	private Bufer ubicacionCompartida; // referencia al objeto compartido
	
	// constructor
	public ResultadoArea( Bufer compartido ) {
		super( "ResultadoArea" );
		ubicacionCompartida = compartido; }
	
	// leer el valor de ubicacionCompartida cuatro veces y sumar los valores
	public void run() {
		
			// estar inactivo de 0 a 3 segundos, leer un valor de Bufer y agregarlo a suma
			try {
				Thread.sleep( ( int ) ( Math.random() * 3001 ) );  ubicacionCompartida.obtener();
			}
			
			// si se interrumpió el subproceso inactivo, imprimir rastreo de la pila
			catch ( InterruptedException excepcion ) { excepcion.printStackTrace();
			} 
		
	//	System.err.println( getName() + " leyo valores, dando un total de: "+ suma + ".\nTerminando " + getName() + "."); 
		
	} // fin del método run
} // fin de la clase Consumidor
