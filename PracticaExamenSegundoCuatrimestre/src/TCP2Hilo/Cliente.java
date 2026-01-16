package TCP2Hilo;

import java.io.IOException;
import java.net.Socket;
import java.net.UnknownHostException;
import java.io.*;
public class Cliente {
	
	public Cliente() {
		try {
			Socket sCliente = new Socket("localhost", 2000);
			
			OutputStream auxSalida = sCliente.getOutputStream();
			DataOutputStream flujoSalida = new DataOutputStream(auxSalida);
			
			InputStream auxEntrada = sCliente.getInputStream();
			DataInputStream flujoEntrada = new DataInputStream(auxEntrada);
			
			flujoSalida.writeUTF("Enviado desde el cliente  al hilo");
			sCliente.close();
		} catch (UnknownHostException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public static void main(String[]args) {
		Cliente cl = new Cliente();
	}

}
