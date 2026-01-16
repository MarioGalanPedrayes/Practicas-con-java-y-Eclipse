package UDP16;

import java.net.*;
public class Cliente {
	 public Cliente() {

		 try {
			 DatagramSocket dSocket = new DatagramSocket();
			 byte[]datos = new byte[100];
			 datos = ("conectado cliente").getBytes();
			 
			 InetAddress direccion = InetAddress.getByName("localhost");
			 
			 DatagramPacket paquete = new DatagramPacket(datos, datos.length, direccion ,8000);
			 dSocket.send(paquete);
			 dSocket.close();

		 }
		 catch(Exception e) {
		 	System.err.println(e.getMessage());
		 }
		 }
		 public static void main(String[]args) {
			 Cliente cl = new Cliente();
		 }
}
