package conexionUPD1;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.net.UnknownHostException;

public class Cliente {
	int puerto = 8000;
	public Cliente() {
		//ES EL EMISOR
		try {
			//Creamos el socket
			DatagramSocket sSocket = new DatagramSocket();
			//Variable para emitir el mensaje
			byte[] buffer = new byte[256];
			
			//Recogemos el nombre del equipo
			InetAddress address= InetAddress.getByName("localhost");
	        
	        //Mensaje que emitimos al server
	        String mensaje="Cliente conectado";
	        
	        //Pasamos el mensaje a bytes
	        buffer = mensaje.getBytes();
	        
	        //Tenemos que enviar el mensaje en Bytes, ya que debemos recogerlo en Bytes
			DatagramPacket mensajeEnviar = new DatagramPacket(buffer,buffer.length, address, puerto);
			//Enviamos el mensaje
			sSocket.send(mensajeEnviar);
			//Cerramos el Socket
			sSocket.close();
		} catch (SocketException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (UnknownHostException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	public static void main(String[]args) {
		
		Cliente cl = new Cliente();
	}
}
