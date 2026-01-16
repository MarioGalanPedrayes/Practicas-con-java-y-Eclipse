package multicast;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.NetworkInterface;

public class Cliente2 {

	int puerto = 12345;
	
	public Cliente2() {
		try {
			//Se crea el socket multicast en el puerto
			MulticastSocket ms = new MulticastSocket(puerto);
			//Se configura la IP del grupo al que nos conectamos
			InetAddress mcastaddr = InetAddress.getByName("225.0.0.1");
			
			InetSocketAddress group = new InetSocketAddress(mcastaddr, 12345);
			
			NetworkInterface netIf = NetworkInterface.getByName("localhost");
			//Nos unimos al grupo
			ms.joinGroup(group,netIf);
			//Recibe el paquete del servidor multicast
			byte[] buf = new byte[1000];
			DatagramPacket recibido = new DatagramPacket(buf,buf.length);
			ms.receive(recibido);
			//Imprimimos el mensaje recibido
			
			String datos=new String(recibido.getData(),0,recibido.getLength()); 
			//Imprimimos el mensaje
			System.out.println("\tMensaje Recibido: " +datos);
			//Abandonamos al grupo
			ms.leaveGroup (group, netIf);
			//Cerramos el grupo
			ms.close();
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	public static void main(String[]args) {
		
		Cliente2 cl = new Cliente2();
	}
}
