package UDP2;
import java.net.*;
public class Servidor {
	 public Servidor() {

		 try {
			 MulticastSocket ms = new MulticastSocket();
			 InetAddress direccion = InetAddress.getByName("225.0.0.1");
			byte[] datos = ("Enviado al grupo").getBytes();
			 DatagramPacket paquete = new DatagramPacket(datos, datos.length, direccion, 8000);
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
