package UDP1;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class Cliente {
	public Cliente() {
		try {
			DatagramSocket so = new DatagramSocket();
			byte[] dat = ("Holita").getBytes();
			InetAddress direccion = InetAddress.getByName("localhost");
			DatagramPacket paquete = new DatagramPacket(dat, dat.length, direccion, 8000);
			so.send(paquete);
			so.close();
		}
		catch(Exception e) {
			System.err.print(e.getMessage());
		}
	}
	public static void main(String[]args) {
		Cliente sr = new Cliente();
		
	}
}
