package MonitorEjemplo;


// BuferSincronizado sincroniza un solo entero compartido.
public class BuferSincronizado implements Bufer{
	private int bufer = -1; // compartido por productor y consumidor
	private boolean BuferLleno = false; // indica si el entero tiene valor o no
	// colocar valor en búfer
	public synchronized void establecer( int valor ) {
		// mientras el entero tenga valor , colocar subproceso en estado de espera
		while ( BuferLleno == true ) {
			try {
			wait();
			} catch ( InterruptedException excepcion ) { }
		} // fin de instrucción while
		bufer = valor; // establecer nuevo valor de bufer
		// indicar que el productor no puede almacenar otro valor
		// hasta que el consumidor recupere el valor actual del búfer
		BuferLleno=true;
		String nombre = null;
		System.err.println( nombre + " escribe " + bufer );
		notify(); // indicar al subproceso en espera que entre al estado listo
	} // fin del método establecer; se libera el bloqueo en BuferSincronizado
	//devolver valor de bufer
	public synchronized int obtener()
	{
		//mientras no haya datos que leer, colocar subproceso en estado de espera
		while ( BuferLleno == false ) {
			try {
				wait();
			}
			catch ( InterruptedException excepcion ) { }
		} // fin de instrucción while
		//indicar que el productor puede almacenar otro valor
		//ya que el consumidor acaba de recuperar el valor de bufer
		BuferLleno=false;
		String nombre = null;
		System.err.println( nombre + " lee " + bufer );
		notify(); // indicar al subproceso en espera que esté listo para ejecutarse
		return bufer;
	} // fin del método obtener; libera bloqueo en BuferSincronizado
}

