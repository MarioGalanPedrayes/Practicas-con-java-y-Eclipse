package UDP2;

import java.net.*;

public class Cliente2 {
	public Cliente2() {

		try {
			MulticastSocket ms = new MulticastSocket(8000);
			InetAddress direccion = InetAddress.getByName("225.0.0.1");
			InetSocketAddress conexion = new InetSocketAddress(direccion, 8000);
			
			NetworkInterface inter = NetworkInterface.getByName("localhost");
			
			ms.joinGroup(conexion, inter);
			
			byte[]datos = new byte[100];
			
			DatagramPacket paquete = new DatagramPacket(datos, datos.length);
			
			ms.receive(paquete);
			String cadena = new String(paquete.getData(), 0, paquete.getLength());
			
			System.out.println(cadena);
			ms.leaveGroup(conexion, inter);
			ms.close();
			

		}
		catch(Exception e) {
			System.err.println(e.getMessage());
		}
		}
		public static void main(String[]args) {
			Cliente2 cl2 = new Cliente2();
		}
}

