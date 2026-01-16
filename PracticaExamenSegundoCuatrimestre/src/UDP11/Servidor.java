package UDP11;
import java.net.*;

public class Servidor {
	
	public Servidor() {
		try {
			
			MulticastSocket sMulti = new MulticastSocket();
			/*InetAddress direccion = InetAddress.getByName("225.0.0.1");
			byte[]datos = new byte[100];
			datos = ("Bienvenido a mi grupo de conexiones").getBytes();*/
			DatagramPacket paquete = 
					new DatagramPacket(("Bienvenido a mi grupo de conexiones").getBytes(), (("Bienvenido a mi grupo de conexiones").getBytes()).length, InetAddress.getByName("225.0.0.1"), 5000);
			sMulti.send(paquete);
			sMulti.close();
		}catch(Exception e) {
			
		}
	}
	
	public static void main(String[]args) {
		Servidor s = new Servidor();
	}

}
