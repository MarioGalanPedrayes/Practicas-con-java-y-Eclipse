package UDP4Simplificando;

import java.io.IOException;
import java.net.*;

public class Servidor {
	
	public Servidor() {
		try {
			//Creo el socket
			DatagramSocket sServidor = new DatagramSocket(8000);
			//Creo el array de bytes donde va a ir los bytes que recibamos
			byte[]cadena = new byte[200];
			//Creamos el paquete para recibir la informacion
			DatagramPacket paquete = new DatagramPacket(cadena, cadena.length);
			//Recibimos el paquete de datos
			sServidor.receive(paquete);
			//Transformamos los bytes a string pasandole:
			//el array de bytes recibido, desde donde queremos que descodifique y la longitud del array
			String datos = new String(paquete.getData(), 0, paquete.getLength());
			//Imprimimos los bytes pasados a cadena
			System.err.println(datos);
			
			//Y cerramos la conexion
			sServidor.close();
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public static void main(String[]args) {
		Servidor sr = new Servidor();
	}

}
