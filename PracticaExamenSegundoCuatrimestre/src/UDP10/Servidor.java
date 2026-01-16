package UDP10;

import java.net.*;
import java.io.*;

public class Servidor {
	
	public Servidor() {
		try {
			
			DatagramSocket sSocket = new DatagramSocket(8000);
			byte[]datos = new byte[100];
			
			DatagramPacket paquete = new DatagramPacket(datos, datos.length);
			
			sSocket.receive(paquete);
			
			String datosRecibidos = new String(paquete.getData(), 0, paquete.getLength());
			
			System.out.println(datosRecibidos);
			
			sSocket.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public static void main(String[]args) {
		Servidor sr = new Servidor();
	}

}
