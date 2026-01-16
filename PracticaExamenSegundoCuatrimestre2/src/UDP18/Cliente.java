package UDP18;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class Cliente {
	public Cliente() {

		try {
			//Creamos el socket para recibir datos que escucha en el puerto 5000
			DatagramSocket soRec = new DatagramSocket(5000);
			//Creamos el socket para enviar datos
			DatagramSocket soEnv = new DatagramSocket();
			//Creo las variables pen bytes que enviarán y recibirán
			byte[]datosRecibidos = new byte[100];
			byte[]datosEnviados = new byte[100];
			//Creo la direccion a donde enviaremos los datos
			InetAddress direccion = InetAddress.getByName("localhost");
			//Convierto una cadena en bytes
			datosEnviados = ("Dato desde el cliente").getBytes();
			/*Creo el paquete que enviaré indicando los datos que enviares, la longitud, la direccion a donde
			 * lo enviare y el puerto
			 */
			DatagramPacket paqueteEnviado = new DatagramPacket(datosEnviados, datosEnviados.length, direccion, 8000);
			//Envio el paquete
			soEnv.send(paqueteEnviado);
			//Creo el paquete que recibira datos, indicando los datos y la longitud
			DatagramPacket paqueteRecibido = new DatagramPacket(datosRecibidos, datosRecibidos.length);
			//Recibido el paquete
			soRec.receive(paqueteRecibido);			
			//Convierto en cadena los datos recibidos el el paquete

			FormateoDatos formatear = new FormateoDatos();
			
			String cadena = formatear.formateado(paqueteRecibido);
			
			System.err.println(cadena);
			
			//Cerramos conexiones
			soRec.close();
			soEnv.close();
		}
		catch(Exception e) {
			System.err.println(e.getMessage());
		}
		}
		public static void main(String[]args) {
			Cliente cl = new Cliente();
		}
}
