package Practica1;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.net.Socket;

public class hiloServidor extends Thread{
	String nombreCliente;
	Socket sCliente;
	
	//Para la clase Persona
	String nombre;
	String apellido;
	public hiloServidor(String nombreCliente, Socket sCliente) {
		this.nombreCliente = nombreCliente;
		this.sCliente = sCliente;
	}
	
	public void run() {
;
		try {
			//Creamos el auxiliar para los mensajes entrantes (los que leen)
			InputStream auxEntrada = sCliente.getInputStream();
			//Creamos el flujo necesario para leer los mensajes entrantes
			DataInputStream flujo_entrada = new DataInputStream(auxEntrada);
			
			//Hacemos lo mismo para los datos de salida (los que escriben)
			OutputStream auxSalida = sCliente.getOutputStream();
			DataOutputStream flujo_salida = new DataOutputStream(auxSalida);
			
			/*Comenzamos a escribir, por cada vez que uno de los dos escriba,
			 * el otro debe leer, si alguno lee sin escribir, el programa dará
			 * una exception
			 */
			flujo_salida.writeUTF("Bienvenido, introduzca su nombre");
			/*Ahora leemos el nombre que escribirá el cliente
			flujo_entrada y le daremos el valor a una variable string
			ya que luego crearemos un objeto "Persona" para poder rescatar esos
			datos y practicar el traspase de objetos"*/
			nombre = flujo_entrada.readUTF();
			flujo_salida.writeUTF("Hola " + nombre + ", Introduce tu apellido");
			
			//Leemos el apellido y creamos un objeto de la clase persona
			apellido = flujo_entrada.readUTF();
			Persona cliente = new Persona(nombre, apellido);
			/*Ahora debemos crear un flujo para enviar el objeto
			 * ya que no sirve con el que realizamos para los valores planos
			 */
			ObjectOutputStream objetoCliente = new ObjectOutputStream(sCliente.getOutputStream());
			//Enviamos el objeto
			objetoCliente.writeObject(cliente);
			//Finalmente cerramos el socket
			sCliente.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
