package multicast;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.MulticastSocket;

public class Servidor {
	int puerto = 12345;
	public Servidor() {
		
		try {
			//Se crea el socket MultiCast
			MulticastSocket ms = new MulticastSocket();
			//Se crea el grupo multicast
			InetAddress grupo = InetAddress.getByName("225.0.0.1");
			String msg= "Bienvenidos al grupo";
			//Se crea el datagrama
			DatagramPacket paquete = new DatagramPacket(msg.getBytes(),msg.length(),grupo,puerto);
			//Se envia el paquete 
			ms.send(paquete);
			//Se cierra el socket
			ms.close();

		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	
	}
	
	public static void main(String[]args) {
		Servidor sr = new Servidor();
	}
}
