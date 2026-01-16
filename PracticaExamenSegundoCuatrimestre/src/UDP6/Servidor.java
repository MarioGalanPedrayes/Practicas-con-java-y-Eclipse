package UDP6;

import java.io.IOException;
import java.net.*;
import java.net.SocketException;

public class Servidor {
	
	public Servidor() {
		try {
			DatagramSocket dtSocket = new DatagramSocket(8000);
			byte[]mensaje = new byte[100];
			
			DatagramPacket paquete = new DatagramPacket(mensaje, mensaje.length);
			
			dtSocket.receive(paquete);
			
			String datos = new String(paquete.getData(), 0, paquete.getLength());
			
			System.out.println(datos);
			dtSocket.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public static void main(String[]args) {
		Servidor sr = new Servidor();
	}

}
