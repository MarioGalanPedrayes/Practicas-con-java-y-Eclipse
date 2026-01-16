package TCP2Hilo;

import java.io.*;
import java.net.Socket;

public class hiloServidor extends Thread{

	
	String numeroCliente;
	Socket sCliente;
	public hiloServidor(Socket sClienteRecibido, String numeroClienteRecibido) {
		this.sCliente = sClienteRecibido;
		this.numeroCliente = numeroClienteRecibido;
	}
	public void run() {
		
		OutputStream auxSal;
		try {
			auxSal = sCliente.getOutputStream();
			DataOutputStream flujoSalida = new DataOutputStream(auxSal);
			
			InputStream auxEnt = sCliente.getInputStream();
			DataInputStream flujoEntrada = new DataInputStream(auxEnt);
			System.err.println(numeroCliente + " envía lo siguiente" );
			System.out.println(flujoEntrada.readUTF());
			sCliente.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
	}
	
}
