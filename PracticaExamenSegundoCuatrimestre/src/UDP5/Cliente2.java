package UDP5;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.NetworkInterface;

public class Cliente2 {
	public Cliente2() {
		try {
			MulticastSocket multi = new MulticastSocket(8000);
			
			InetAddress multiDireccion = InetAddress.getByName("225.0.0.1");
			InetSocketAddress group = new InetSocketAddress(multiDireccion, 8000);
			
			
			NetworkInterface netInterface = NetworkInterface.getByName("localhost");
			multi.joinGroup(group,netInterface);
			byte[] mensajeByte = new byte[30];
			DatagramPacket paqueteRecibido = new DatagramPacket(mensajeByte, mensajeByte.length);
			
			multi.receive(paqueteRecibido);
			
			String datos = new String(paqueteRecibido.getData(), 0, paqueteRecibido.getLength());
			System.out.println("Mensaje recibido al grupo: " + datos);
			
			multi.leaveGroup(group, netInterface);
			multi.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public static void main(String[]args) {
		Cliente2 cl = new Cliente2();
	}

}
