package UDP3;

import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.NetworkInterface;

public class Cliente1 {
	public Cliente1() {
		try {
			MulticastSocket ms = new MulticastSocket(8000);
			InetAddress direcion = InetAddress.getByName("225.0.0.1");
			InetSocketAddress conexion = new InetSocketAddress(direcion, 8000);
			NetworkInterface inter = NetworkInterface.getByName("localhost");
			
			ms.joinGroup(conexion, inter);
			byte[]dat = new byte[100];
			DatagramPacket paquete = new DatagramPacket(dat,dat.length);
			ms.receive(paquete);
			String mensaje = new String(paquete.getData(), 0, paquete.getLength());
			System.out.println(mensaje);
			ms.leaveGroup(conexion, inter);
			ms.close();
		}
		catch(Exception e) {
			System.err.print(e.getMessage());
		}
	}
	public static void main(String[]args) {
		Cliente1 sr = new Cliente1();
		
	}
}
