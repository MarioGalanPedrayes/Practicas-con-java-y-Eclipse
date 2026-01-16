package UDP13;
import java.net.*;
public class Cliente2 {
	
	public Cliente2() {
		try {
			MulticastSocket ms = new MulticastSocket(8000);
			InetAddress direccion = InetAddress.getByName("225.0.0.1");
			InetSocketAddress conexion  = new InetSocketAddress(direccion, 8000);
			NetworkInterface inte = NetworkInterface.getByName("localhost");
			
			ms.joinGroup(conexion, inte);
			
			byte [] mensaje = new byte[100];
			DatagramPacket paquete = new DatagramPacket(mensaje, mensaje.length);
			ms.receive(paquete);
			String datos = new String(paquete.getData(), 0, paquete.getLength());
			System.err.println(datos);
			ms.leaveGroup(conexion, inte);
			ms.close();
		}
		catch(Exception e) {
			System.err.println(e.getMessage());
		}
	}
	
	public static void main(String[]args) {
		Cliente2 sr = new Cliente2();
	}

}
