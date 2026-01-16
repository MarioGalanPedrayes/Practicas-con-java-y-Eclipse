package UDP8;
import java.io.IOException;
import java.net.*;
public class Cliente {

	public Cliente() {
		try {
			DatagramSocket sSocket = new DatagramSocket();
			byte[]mensaje = new byte[100];
			
			InetAddress direccion = InetAddress.getByName("localhost");
			mensaje = ("hola buenas").getBytes();
			DatagramPacket paquetito = new DatagramPacket(mensaje, mensaje.length, direccion, 800);
			
			sSocket.send(paquetito);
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
