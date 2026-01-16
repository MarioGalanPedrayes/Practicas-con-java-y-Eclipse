package TCP1;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.UnknownHostException;

public class Cliente {
	
	public Cliente() {
		int Puerto = 2000;
		String Host = "localhost";
		
		try {
			Socket sCliente = new Socket(Host, Puerto);
			
			OutputStream auxSal = sCliente.getOutputStream();
			DataOutputStream flujoSalida = new DataOutputStream(auxSal);
			
			InputStream auxEnt = sCliente.getInputStream();
			DataInputStream flujoEntrada = new DataInputStream(auxEnt);
			
			
			flujoSalida.writeUTF("Enviado desde el cliente");
		} catch (UnknownHostException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public static void main (String[]args) {
		Cliente cl = new Cliente();
	}

}
