package UDP7;
import java.io.IOException;
import java.net.*;

public class Cliente {
	
	public Cliente() {
		try {
			DatagramSocket socket = new DatagramSocket();
			byte[]mensaje = new byte[100];
			
			InetAddress direccion = InetAddress.getByName("localhost");
			
			mensaje = ("Hola buenos días").getBytes();
			
			DatagramPacket paquete = new DatagramPacket(mensaje, mensaje.length, direccion, 8000);
			
			socket.send(paquete);
			socket.close();
		} catch (IOException  e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	public static void main(String[]args) {
		Cliente cl = new Cliente();
	}

}
