package MGP;

import java.io.DataInputStream;
import java.io.InputStream;
import java.net.Socket;
import java.util.concurrent.Semaphore;
//Este sería el hilo ya que se encarga del proceso del cliente pero no es el cliente conectandose
public class Cliente extends Thread{
	static final String HOST = "localhost";
	static final int Puerto=2000;
	

	Semaphore turno;
	public Cliente(Semaphore turno) {
		this.turno = turno;
	}
	
	public void run() {
		try{
			turno.acquire();
			//Creo el socket del cliente y me conecto
			Socket sCliente = new Socket( HOST , Puerto );
			//Preparo el objeto para recibir los datos (inputStream se utiliza para leer los datos enviados a través de outputstream)
			InputStream aux = sCliente.getInputStream();
			//Creo el flujo de entrada para datos (es necesario un flujo)
			DataInputStream flujo_entrada = new DataInputStream( aux );
			//Leo el mensaje enviado a través de outputStream
			System.out.println( flujo_entrada.readUTF());
			//Cierro el cliente
			sCliente.close();
		} catch( Exception e ) {
		System.out.println( e.getMessage() );
		}
	}
	
}
