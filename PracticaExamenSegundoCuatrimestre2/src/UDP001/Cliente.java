package UDP001;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class Cliente {
	public Cliente() {
		try {
			
			DatagramSocket soRe = new DatagramSocket(5000);
			
			DatagramSocket soEn = new DatagramSocket();
			InetAddress direccion = InetAddress.getByName("localhost");
			
			byte[]datoRe = new byte[100];
			byte[]datoEn = ("Enviado des del cliente").getBytes();
			
			DatagramPacket paqueteRe = new DatagramPacket(datoRe, datoRe.length);
			DatagramPacket paqueteEn = new DatagramPacket(datoEn, datoEn.length, direccion, 8000);
			
			soEn.send(paqueteEn);
			soRe.receive(paqueteRe);
			
			
			String cadena = new String(paqueteRe.getData(), 0, paqueteRe.getLength());
			System.out.println(cadena);
			
			
			soRe.close();
			soEn.close();
		}catch(Exception e) {
			System.err.println(e.getMessage());
		}
	}
	public static void main(String[]args) {
		Cliente sr = new Cliente();
	}

}
