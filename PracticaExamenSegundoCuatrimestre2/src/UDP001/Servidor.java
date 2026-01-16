package UDP001;

import java.net.*;

public class Servidor {

	public Servidor() {
		try {
			DatagramSocket soRe = new DatagramSocket(8000);
			
			DatagramSocket soEn = new DatagramSocket();
			InetAddress direccion = InetAddress.getByName("localhost");
			
			byte[]datoRe = new byte[100];
			byte[]datoEn = ("Enviado des del servidor").getBytes();
			
			DatagramPacket paqueteRe = new DatagramPacket(datoRe, datoRe.length);
			DatagramPacket paqueteEn = new DatagramPacket(datoEn, datoEn.length, direccion, 5000);
			
			soRe.receive(paqueteRe);
			soEn.send(paqueteEn);
			
			String cadena = new String(paqueteRe.getData(), 0, paqueteRe.getLength());
			System.out.println(cadena);
			
			
			soRe.close();
			soEn.close();
			
		}catch(Exception e) {
			System.err.println(e.getMessage());
		}
	}
	public static void main(String[]args) {
		Servidor sr = new Servidor();
	}
}
/*


public Servidor() {
try {
	
	
}catch(Exception e) {
	System.err.println(e.getMessage())
}
}
public static void main(String[]args) {
Servidor sr = new Servidor();
}

*/
