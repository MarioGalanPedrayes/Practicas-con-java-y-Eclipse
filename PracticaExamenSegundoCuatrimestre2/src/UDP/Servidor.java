package UDP;

import java.net.DatagramPacket;
import java.net.DatagramSocket;

public class Servidor {
	
	public Servidor() {
		try {
			DatagramSocket dSo = new DatagramSocket(8000);
			byte[]mensaje = new byte[100];
			
			
			DatagramPacket paquete = new DatagramPacket(mensaje, mensaje.length);
			
			dSo.receive(paquete);
			
			String dat = new String(paquete.getData(), 0, paquete.getLength());
			System.out.println(dat);
			dSo.close();
		}
		catch(Exception e) {
			System.err.print(e.getMessage());
		}
	}
	public static void main(String[]args) {
		Servidor sr = new Servidor();
		
	}

}
