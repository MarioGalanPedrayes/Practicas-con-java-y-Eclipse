package conexionUPD1;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.SocketException;

public class Servidor {
	int puerto = 8000;
	public Servidor() {
		//ES EL RECEPTOR
		DatagramSocket sSocket;
		try {
			//Abrimos el socket
			sSocket = new DatagramSocket(puerto);
			//Creamos la variable que recogerá el mensaje recibido
			byte [] cadena = new byte[1000] ; 
			
			//Indicamos que recibiremos un mensaje de esa longitud
			DatagramPacket mensaje = new DatagramPacket(cadena, cadena.length); 
			
			//Recibimos el mensaje
			sSocket.receive(mensaje);
						
			String datos=new String(mensaje.getData(),0,mensaje.getLength()); 
			//Imprimimos el mensaje
			System.out.println("\tMensaje Recibido: " +datos);
			//Cerramos el socket
			sSocket.close();
			
		} catch (SocketException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		

	}
	
	public static void main(String[]args) {
		Servidor sv = new Servidor();
	}
}
