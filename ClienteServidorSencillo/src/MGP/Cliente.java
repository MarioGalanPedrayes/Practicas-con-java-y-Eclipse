package MGP;

import java.io.DataInputStream;
import java.io.InputStream;
import java.net.Socket;

public class Cliente {
	static final String HOST = "localhost";
	static final int Puerto=2000;
	
	public Cliente() {
		try{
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
	
	public static void main( String[] arg ) {
		new Cliente();
	}
}
