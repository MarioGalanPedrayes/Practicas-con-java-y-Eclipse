package UDP002;

import java.net.*;

public class Servidor {
	
	public Servidor() {
		try {
			MulticastSocket ms = new MulticastSocket();
			InetAddress direccion = InetAddress.getByName("225.0.0.1");
			
			byte[]dato = new byte[100];
			dato = ("Bienvenido al grupo clientes").getBytes();
			DatagramPacket paqueteEn = new DatagramPacket(dato, dato.length, direccion, 8000);
			
			
			ms.send(paqueteEn);
			
			ms.close();
		}catch(Exception e) {
			System.err.println(e.getMessage());
		}
		}
		public static void main(String[]args) {
		Servidor sr = new Servidor();
		}


}
