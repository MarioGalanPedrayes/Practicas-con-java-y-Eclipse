package UDP11;

import java.net.*;
public class Cliente1 {
	
	public Cliente1() {
		try {
			
			MulticastSocket ms = new MulticastSocket(5000);
			InetAddress direccion = InetAddress.getByName("225.0.0.1");
			
			InetSocketAddress conexion = new InetSocketAddress(direccion, 5000);
			
			NetworkInterface interfaz = NetworkInterface.getByName("localhost");
			
			ms.joinGroup(conexion, interfaz);
		
			byte[] datos = new byte[100];
			DatagramPacket paquete = new DatagramPacket(datos, datos.length);
			
			ms.receive(paquete);
			
			String recibido = new String(paquete.getData(), 0, paquete.getLength());
			System.out.println(recibido);
			ms.leaveGroup(conexion, interfaz);
			ms.close();
			
		}catch(Exception e) {
			
		}
	}
	
	public static void main(String[]aeb) {
		Cliente1 cl = new Cliente1();
	}

}
