package TCP7;

import java.net.*;
import java.io.*;

public class HiloServer extends Thread{
	
	String numeroCliente;
	Socket sCliente;
	
	String nombre;
	String apellido;
	public HiloServer(String numeroClienteRecibido, Socket sClienteRecibido) {
		this.numeroCliente = numeroClienteRecibido;
		this.sCliente = sClienteRecibido;
	}
	
	public void run() {
		try {
			
			InputStream auxEntrada = sCliente.getInputStream();
			OutputStream auxSalida = sCliente.getOutputStream();
			
			DataInputStream flujoEntrada = new DataInputStream(auxEntrada);
			DataOutputStream flujoSalida = new DataOutputStream(auxSalida);
			
			flujoSalida.writeUTF(numeroCliente + " se ha conectado, escriba algo");
			System.out.println(flujoEntrada.readUTF());
			
		}
		catch(Exception e) {
			System.err.println(e.getMessage());
		}
	}
}
