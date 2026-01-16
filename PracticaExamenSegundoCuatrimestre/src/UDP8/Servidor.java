package UDP8;

import java.io.IOException;
import java.net.*;

public class Servidor {

	public Servidor() {
		try {
			DatagramSocket dSocket = new DatagramSocket(800);
			byte[] mensaje = new byte[100];
			
			DatagramPacket paquete = new DatagramPacket(mensaje, mensaje.length);
			
			dSocket.receive(paquete);
			
			String datos = new String(paquete.getData(), 0, paquete.getLength());
			System.out.println(datos);
			dSocket.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	public static void main(String[]args) {
		Servidor sr = new Servidor();
	}
}

