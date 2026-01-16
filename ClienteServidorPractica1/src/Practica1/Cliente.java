package Practica1;

import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.net.Socket;

public class Cliente {
	
	final static int Puerto = 200;
	
	public Cliente() {
		try {
			//Creamos el socket que se conectará al cliente
			Socket sCliente = new Socket("localhost", Puerto);
			
			//Creamos el auxiliar para los mensajes entrantes
			InputStream auxEntrada = sCliente.getInputStream();
			//Creamos el flujo necesario para leer los mensajes entrantes
			DataInputStream flujo_entrada = new DataInputStream(auxEntrada);
			
			//Hacemos lo mismo para los datos de salida
			OutputStream auxSalida = sCliente.getOutputStream();
			DataOutputStream flujo_salida = new DataOutputStream(auxSalida);
			/*Como ahora el hiloServidor nos dará la bienvenida
			solicitando nuestro nombre, leemos*/
			System.out.println(flujo_entrada.readUTF());
			/*Ahora escribirmos el nombre, para ello, es necesaria
			 * la instanciación de la siguiente clase para escribir por
			 * teclado
			 */
			//Para leer por consola
			BufferedReader reader=new BufferedReader(new InputStreamReader(System.in));
			flujo_salida.writeUTF(reader.readLine());
			//Leemos la respuesta solicitando el apellido
			System.out.println(flujo_entrada.readUTF());
			//Y escribimos el apellido
			flujo_salida.writeUTF(reader.readLine());
			/*Ahora recibiremos el objetoCliente
			 * desde el hiloServidor, por lo que debemos
			 * crear el flujo para que entren objetos
			 */
			ObjectInputStream objetoCliente = new ObjectInputStream(sCliente.getInputStream());
			/*Recibimos el objeto*/
			Persona cliente = (Persona) objetoCliente.readObject();
			System.out.println(cliente.getDesdeCliente());
			//Finalmente cerramos el socket
			sCliente.close();
		}
		catch(Exception ex) {
			System.err.println("La exception es la siguiente " +
		ex);
		}
	}
	
	public static void main(String[]args) {
		Cliente sc = new Cliente();
	}

}
