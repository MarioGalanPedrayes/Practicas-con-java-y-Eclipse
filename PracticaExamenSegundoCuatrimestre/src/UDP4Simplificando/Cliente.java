package UDP4Simplificando;

import java.io.IOException;
import java.net.*;
public class Cliente {

	public Cliente() {
		
		
		try {
			//Creamos el socket cliente
			DatagramSocket sCliente = new DatagramSocket();
			//Array de bytes que vamos a enviar
			byte[]mensajeEnviar = new byte[200];

			sCliente.send(new DatagramPacket(("Cliente se ha conectado").getBytes(),
					(("Cliente se ha conectado").getBytes()).length, 
					InetAddress.getByName("127.0.0.1"), 
					8000));
			//Cerramos la conexion
			sCliente.close();
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public static void main(String[]args) {
		Cliente cl = new Cliente();
	}
}
