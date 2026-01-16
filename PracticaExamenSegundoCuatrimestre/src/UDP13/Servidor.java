package UDP13;
import java.net.*;
public class Servidor {
	
	public Servidor() {
		try {
			MulticastSocket ms = new MulticastSocket();
			InetAddress direccion = InetAddress.getByName("225.0.0.1");
			String mensaje = "Hola holita";
			DatagramPacket paquete = new DatagramPacket(mensaje.getBytes(), (mensaje.getBytes()).length, direccion, 8000);
			ms.send(paquete);
			ms.close();
			
		}
		catch(Exception e) {
			System.err.println(e.getMessage());
		}
	}
	
	public static void main(String[]args) {
		Servidor sr = new Servidor();
	}

}
