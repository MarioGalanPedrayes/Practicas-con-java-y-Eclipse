package UDP16;

import java.net.*;

public class Servidor {
	 public Servidor() {

		 try {
			 DatagramSocket dSocket = new DatagramSocket(8000);
			 
			 byte[]datos = new byte[100];
			 
			 DatagramPacket paquete = new DatagramPacket(datos, datos.length);
			 dSocket.receive(paquete);
			 
			 String cadena = new String(paquete.getData(), 0, paquete.getLength());
			 System.err.println(cadena);
			 dSocket.close();
		 }
		 catch(Exception e) {
		 	System.err.println(e.getMessage());
		 }
		 }
		 public static void main(String[]args) {
			 Servidor sr = new Servidor();
		 }
}
