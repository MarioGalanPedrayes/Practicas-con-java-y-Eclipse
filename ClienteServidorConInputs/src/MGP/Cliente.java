package MGP;
import java.io.*;
import java.net.*;

public class Cliente {

	static final String Host = "localhost";
	static final int Puerto=2000;
	public Cliente( ) {
		try{
			// Me conecto al servidor en un detrminado puerto
			Socket sCliente = new Socket( Host, Puerto );
			// TAREAS QUE REALIZA EL CLIENTE
			InputStream entrada=sCliente.getInputStream();;

			DataInputStream flujoEntrada = new DataInputStream(entrada);
			flujoEntrada.readUTF();
			
			//Cierro los flujos
			flujoEntrada.close(); 
			entrada.close(); 
			// y luego Cierro el socket
			sCliente.close();

		} catch( Exception e ) {
			System.out.println( e.getMessage() );
		}
		
	}
	public static void main( String[] arg ) {
		new Cliente();
	}

}
