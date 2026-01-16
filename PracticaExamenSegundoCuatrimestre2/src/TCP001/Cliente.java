package TCP001;

import java.net.*;
import java.io.*;
public class Cliente {
	
	public Cliente() {
		try {
			Socket sCliente = new Socket("localhost", 8000);
			
			OutputStream auxSalida = sCliente.getOutputStream();
			InputStream auxEntrada = sCliente.getInputStream();
			
			DataOutputStream flujoSalida = new DataOutputStream(auxSalida);
			DataInputStream flujoEntrada = new DataInputStream(auxEntrada);	
			BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
			
			System.out.println(flujoEntrada.readUTF());
			flujoSalida.writeUTF(reader.readLine());
		}
		catch(Exception e) {
			System.err.print(e.getMessage());
		}
	}
	public static void main(String[]args) {
		Cliente sr = new Cliente();
		
	}

}
