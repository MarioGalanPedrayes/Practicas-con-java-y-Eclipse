package UDP7;

import java.io.IOException;
import java.net.*;
import java.net.SocketException;

public class Servidor {

	public Servidor() {
		try {
			DatagramSocket socket = new DatagramSocket(8000);
			byte[]mensaje = new byte[100];
			DatagramPacket paquete = new DatagramPacket(mensaje, mensaje.length);
			socket.receive(paquete);
			System.out.println(new String(paquete.getData(), 0, paquete.getLength()));
			socket.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}
	
	public static void main(String []args) {
		Servidor sr = new Servidor();

	}
}
