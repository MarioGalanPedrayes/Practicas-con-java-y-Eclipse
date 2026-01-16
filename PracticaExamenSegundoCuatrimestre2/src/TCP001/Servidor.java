package TCP001;

import java.net.*;
import java.io.*;
public class Servidor {

	public Servidor() {
		try {
			
			ServerSocket sr = new ServerSocket(8000);
			
			Socket sCliente = sr.accept();
			
			OutputStream auxSalida = sCliente.getOutputStream();
			InputStream auxEntrada = sCliente.getInputStream();
			
			DataOutputStream flujoSalida = new DataOutputStream(auxSalida);
			DataInputStream flujoEntrada = new DataInputStream(auxEntrada);
			
			flujoSalida.writeUTF("HOLA DON PEPE");
			System.out.println(flujoEntrada.readUTF());
		}
		catch(Exception e) {
			System.err.print(e.getMessage());
		}
	}
	public static void main(String[]args) {
		Servidor sr = new Servidor();
		
	}
	
	

}

/*public Servidor() {
		try {
			
		}
		catch(Exception e) {
			System.err.print(e.getMessage());
		}
	}
	public static void main(String[]args) {
		Servidor sr = new Servidor();
		
	}*/
