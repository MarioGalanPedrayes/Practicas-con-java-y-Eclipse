package Practica1;

import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {
	
	/*Lo primerol es definir el puerto*/
	static final int Puerto = 200;
	
	public Servidor() {
		try {
			/*Para empezar, lo primero es crear el socket
			 * y en que puerto escucha*/
			ServerSocket skServidor = new ServerSocket(Puerto);
			/*¿Cuantar peticiones queremos que escuche
			 * el servidor? Nosotros ponemos 4
			 */
			for(int i = 0; i < 4; i++) {
				/*Creamos el socket del cliente, que se conectara a nuestro
				 * socket servidor
				 */
				Socket sCliente = skServidor.accept();
				System.err.println("Cliente " + i +" conectado");
				/*Como queremos que el servidor sea capaz de atender
				 * varias peticiones a la vez, debemos crear un hilo,
				 * ya que la siguiente operacion es bloqueante y si no, 
				 * el servidor se bloquearia hasta atender al cliente
				 */
				
				(new hiloServidor("Cliente número " + i, sCliente)).start();
				
			}
		}
		catch(Exception ex){
			System.err.println("La exception es la siguiente " +
					ex);
		}
		
	}
	
	public static void main(String[]args) {
		Servidor sv = new Servidor();
	}


}
