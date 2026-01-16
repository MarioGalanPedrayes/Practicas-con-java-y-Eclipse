package MGP;
import java.io.* ;
import java.net.* ;
public class Servidor {
	static final int Puerto=2000;
	public Servidor() {
		try {
			// Inicio la escucha del servidor en un determinado puerto
			ServerSocket skServidor = new ServerSocket(Puerto);
			System.out.println("Escucho el puerto " + Puerto );
			// Espero a que se conecte un cliente y creo un nuevo socket para el cliente
			Socket sCliente = skServidor.accept();
			// ATENDER PETICIÓN DEL CLIENTE
			OutputStream salida = sCliente.getOutputStream();
			DataOutputStream flujoSalida = new DataOutputStream(salida);
			flujoSalida.writeUTF(salida.toString());
			
			//Cierro los flujos
			flujoSalida.close(); 
			salida.close(); 
			//y luego Cierro el socket
			sCliente.close();
	
		} catch( Exception e ) {
			System.out.println( e.getMessage() );
		}
	}
	
	public static void main( String[] arg ) {
		new Servidor();
	}


}
