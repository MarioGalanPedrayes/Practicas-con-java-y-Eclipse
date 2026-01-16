package TCP7;

import java.net.*;
import java.io.*;
public class Cliente {
	
	public Cliente() {
		
		try {
			Socket sCliente = new Socket("localhost",5000);
			
			InputStream auxEntrada = sCliente.getInputStream();
			OutputStream auxSalida = sCliente.getOutputStream();
			
			DataInputStream flujoEntrada = new DataInputStream(auxEntrada);
			DataOutputStream flujoSalida = new DataOutputStream(auxSalida);
			
					
			BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
			System.out.println(flujoEntrada.readUTF());
			flujoSalida.writeUTF(reader.readLine());
		}
		catch(Exception e) {
			System.err.println(e.getMessage());
		}
		
	}
	public static void main(String[] args) {
	
		Cliente cl = new Cliente();

	}


}
