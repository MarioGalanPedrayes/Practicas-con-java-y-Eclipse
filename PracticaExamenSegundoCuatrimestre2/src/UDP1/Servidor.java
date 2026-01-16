package UDP1;

import java.net.DatagramPacket;
import java.net.DatagramSocket;

public class Servidor {
	public Servidor() {
		try {
			DatagramSocket dr = new DatagramSocket(8000);
			byte[]dato = new byte[100];
			
			DatagramPacket paquete = new DatagramPacket(dato, dato.length);
			dr.receive(paquete);
			String mensaje = new String(paquete.getData(), 0, paquete.getLength());
			System.out.println(mensaje);
			dr.close();
			
		}
		catch(Exception e) {
			System.err.print(e.getMessage());
		}
	}
	public static void main(String[]args) {
		Servidor sr = new Servidor();
		
	}

}
