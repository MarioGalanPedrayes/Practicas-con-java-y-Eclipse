package TCP1;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {
	
	public Servidor() {
		try {
			
			int Puerto = 2000;
			System.out.println("Escuchando desde el puerto " + Puerto);
			ServerSocket sSocket = new ServerSocket(Puerto);
			Socket sCliente = sSocket.accept();
			
			OutputStream aux =  sCliente.getOutputStream();
			DataOutputStream flujoSalida = new DataOutputStream(aux);
			
			InputStream auxInt = sCliente.getInputStream();
			DataInputStream flujoEntrada = new DataInputStream(auxInt);
			
			System.out.println(flujoEntrada.readUTF());
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public static void main(String[]args) {
		Servidor sr = new Servidor();
	}

}
