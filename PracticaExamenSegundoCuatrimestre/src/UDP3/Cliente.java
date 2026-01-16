package UDP3;

import java.io.IOException;
import java.net.*;
public class Cliente {

	public Cliente() {
		
		
		try {
			//Creamos el socket cliente
			DatagramSocket sCliente = new DatagramSocket();
			//Array de bytes que vamos a enviar
			byte[]mensajeEnviar = new byte[200];
			//Direccion de la conexion
			//Dirección de localhost por defecto: 127.0.0.1
			InetAddress direccion = InetAddress.getByName("127.0.0.1");
			//Mensaje a enviar
			String mensaje = "Cliente se ha conectado";
			//Transformamos la cadena a bytes
			mensajeEnviar = mensaje.getBytes();
			//Creamos el paquete que vamos a enviar pasandole:
			//El mensaje en bytes, la longitud, la direccion y el puerto
			DatagramPacket paqueteEnviar = new DatagramPacket(mensajeEnviar, mensajeEnviar.length, direccion, 8000);
			//Enviamos el paquete
			sCliente.send(paqueteEnviar);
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
