package UDP12;
import java.net.*;
import java.io.*;
public class Servidor {
	public Servidor() {
		try {
			DatagramSocket dSo = new DatagramSocket(8000);
			byte[]dat = new byte[100];
			DatagramPacket paquete = new DatagramPacket(dat, dat.length);
			dSo.receive(paquete);
			String mensaje = new String(paquete.getData(), 0, paquete.getLength());
			
			System.out.println(mensaje);
			dSo.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public static void main(String[]args) {
		Servidor sr = new Servidor();
	}
	

}
