package UDP12;
import java.net.*;
import java.io.*;
public class Cliente {

	public Cliente() {
		try {
			DatagramSocket so = new DatagramSocket();
			byte[]dat = new byte[100];
			InetAddress direccion = InetAddress.getByName("localhost");
			dat = ("Hola don pepito").getBytes();
			DatagramPacket paquete = new DatagramPacket(dat, dat.length, direccion, 8000);
			so.send(paquete);
			so.close();
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public static void main(String[]args) {
		Cliente cl = new Cliente();
	}
}
