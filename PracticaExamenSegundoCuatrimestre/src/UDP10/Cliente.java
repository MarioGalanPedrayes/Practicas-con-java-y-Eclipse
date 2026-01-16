package UDP10;
import java.net.*;
import java.io.*;

public class Cliente {
	
	public Cliente() {
		try {
			
			DatagramSocket sSocket = new DatagramSocket();
			byte[]datos = new byte[100];
			
			datos = ("Datos enviados desde el cliente").getBytes();
			
			InetAddress direccion = InetAddress.getByName("localhost");
			
			DatagramPacket paquete = new DatagramPacket(datos, datos.length, direccion, 8000);
			sSocket.send(paquete);
			sSocket.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public static void main(String[]args) {
		Cliente cl = new Cliente();
	}

}
