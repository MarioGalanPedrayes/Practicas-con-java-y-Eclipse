package UDP002;
import java.net.*;
public class Cliente {
	
	public Cliente() {
		try {
			
			MulticastSocket ms = new MulticastSocket(8000);
			InetAddress direccion =  InetAddress.getByName("225.0.0.1");
			InetSocketAddress conexion = new InetSocketAddress(direccion, 8000);
			NetworkInterface inter = NetworkInterface.getByName("localhost");
			
			ms.joinGroup(conexion, inter);
			byte[]dato = new byte[100];
			DatagramPacket paquete = new DatagramPacket(dato, dato.length);
			ms.receive(paquete);
			
			String cadena = new String(paquete.getData(), 0, paquete.getLength());
			System.out.println(cadena);
			
			ms.leaveGroup(conexion, inter);
			ms.close();
		}catch(Exception e) {
			System.err.println(e.getMessage());
		}
		}
		public static void main(String[]args) {
			Cliente sr = new Cliente();
		}


}
