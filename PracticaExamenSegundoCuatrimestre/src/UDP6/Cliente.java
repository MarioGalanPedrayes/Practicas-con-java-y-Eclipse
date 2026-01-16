package UDP6;

import java.io.IOException;
import java.net.*;


public class Cliente {
	
	public Cliente() {
		try {
			DatagramSocket dtSocket = new DatagramSocket();
			
			InetAddress direccion = InetAddress.getByName("localhost");
			int Puerto = 8000;
			byte[]mensajeAEnviar = new byte[100];
			
			mensajeAEnviar = ("hola").getBytes();
			
			DatagramPacket paquete = new DatagramPacket(mensajeAEnviar, mensajeAEnviar.length, direccion, Puerto);
			
			dtSocket.send(paquete);
			
			dtSocket.close();
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	public static void main (String[]args) {
		Cliente cl = new Cliente();
	}

}
