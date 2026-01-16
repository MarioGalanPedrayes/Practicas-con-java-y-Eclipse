package UDP5;

import java.net.InetAddress;

import java.io.IOException;
import java.net.*;
public class Servidor {

	public Servidor() {
		
		try {
			MulticastSocket multi = new MulticastSocket();
			InetAddress direccion = InetAddress.getByName("225.0.0.1");
			String mensaje = "Bienvenute al mio grupo";
			DatagramPacket paqueteEnviado = new DatagramPacket(mensaje.getBytes(), mensaje.length(), direccion, 8000);
			multi.send(paqueteEnviado);
			multi.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}
	
	public static void main(String[]args) {
		Servidor sr = new Servidor();
	}
}
