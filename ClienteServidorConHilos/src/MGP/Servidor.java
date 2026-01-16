package MGP;
import java.io.* ;
import java.net.* ;
import java.util.concurrent.Semaphore;
public class Servidor extends Thread{
	
	static final int Puerto=2000;
	
	Semaphore turno;
	public Servidor(Semaphore turno) {
		this.turno = turno;
	}
	
	public void run() {
		try {
			//Creamos el socket e indicamos que el servidor está escuchando
			ServerSocket skServidor = new ServerSocket(Puerto);
			System.out.println("Escucho el puerto " + Puerto );
			for ( int nCli = 0; nCli < 3; nCli++) { // atiende a 3 clientes
				/*Esta operación es bloqueante, lo que quiere decir que hasta que no se conecte un cliente, la
				 * ejecución no avanza
				 */
				turno.release();
				Socket sCliente = skServidor.accept();
				//Si el servidor avanza es porque un cliente se ha conectado
				System.out.println("Sirvo al cliente " + nCli);
				//Preparo un objeto output para mandar un mensaje al cliente (output se utiliza para escribir datos)
				OutputStream aux = sCliente.getOutputStream();
				//Creo el flujo de salida necesario (es necesario un flujo para enviar y recibir datos)
				DataOutputStream flujo_salida= new DataOutputStream( aux );
				//Escribo el mensaje deseado
				flujo_salida.writeUTF( "Hola cliente " + nCli + ", mensaje enviado desde el servidor");
				//Cerramos la conexión del cliente
				//sCliente.close();
			}

			//Cerramos la conexión del servidor
			skServidor.close();
		} catch( Exception e ) {
			System.out.println( e.getMessage() );
		}
	}
	
}
