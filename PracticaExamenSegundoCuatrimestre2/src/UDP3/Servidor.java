package UDP3;

import java.net.*;

public class Servidor {
	public Servidor() {
		try {
			
			MulticastSocket ms = new MulticastSocket(8000);
			
			InetAddress direccion = InetAddress.getByName("225.0.0.1");
			byte[]dat = ("Hola a todos").getBytes();
			DatagramPacket paquete = new DatagramPacket(dat, dat.length, direccion, 8000);
			ms.send(paquete);
			ms.close();
			
		}
		catch(Exception e) {
			System.err.print(e.getMessage());
		}
	}
	public static void main(String[]args) {
		Servidor sr = new Servidor();
		
	}
}
