package UDP9;
import java.net.*;
import java.io.*;
public class Servidor {
	
	public Servidor() {
		try {
			DatagramSocket so = new DatagramSocket(8000);
			byte[]mensaje = new byte[100];
			
			DatagramPacket paquete = new DatagramPacket(mensaje, mensaje.length);
			so.receive(paquete);
			String datos = new String(paquete.getData(), 0, paquete.getLength());
			System.out.println(datos);
			so.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public static void main(String[]args) {
		Servidor sr = new Servidor();
	}

}
