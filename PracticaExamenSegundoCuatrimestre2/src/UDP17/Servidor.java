package UDP17;

import java.net.*;

public class Servidor {
	
	public Servidor() {

		try {
			//Creo un socket apuntando a que recibirá en el puerto 8000
			DatagramSocket soRec = new DatagramSocket(8000);
			//Creo un socket apuntando a que enviará
			DatagramSocket soEnv = new DatagramSocket();
			//Creo las variables en bytes que enviarán y recibirán
			byte[]datosRecibidos = new byte[100];
			byte[]datosEnviados = new byte[100];
			//Creo la dirección a donde lo enviaré
			InetAddress direccion = InetAddress.getByName("localhost");
			//Convierto en bytes 
			datosEnviados = ("Dato desde el servidor").getBytes();
			//Creo el paquete para lo recibido diciendole en que variable lo recibimos y la longitud de esta
			DatagramPacket paqueteRecibido = new DatagramPacket(datosRecibidos, datosRecibidos.length);		
			//Recibo el paquete
			soRec.receive(paqueteRecibido);
			//Convierto en cadena los datos del paquete recibido
			String cadena = new String(paqueteRecibido.getData(), 0, paqueteRecibido.getLength());
			System.err.println(cadena);
			/*Creamos un paquete para enviar, dandole los datos enviados, la longitud de los datos, la direccion y el puerto por
			el que escucha el otro socket*/
			DatagramPacket paqueteEnviado = new DatagramPacket(datosEnviados, datosEnviados.length, direccion, 5000);
			//Enviamos el paquete
			soEnv.send(paqueteEnviado);
			//Cerramos conexiones
			soRec.close();
			soEnv.close();
		}
		catch(Exception e) {
			System.err.println(e.getMessage());
		}
		}
		public static void main(String[]args) {
			Servidor sr = new Servidor();
		}
}
