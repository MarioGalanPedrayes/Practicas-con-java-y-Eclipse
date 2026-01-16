package TCP4;

import java.io.*;
import java.net.*;

public class HiloServidor extends Thread{
	String numeroCliente;
	Socket sCliente;
	//Variables programa
	String nombre;
	String apellido;
	int edad;
	public HiloServidor(String numeroClienteRecibido, Socket sClienteRecibido) {
		this.numeroCliente = numeroClienteRecibido;
		this.sCliente = sClienteRecibido;
	}
	
	public void run() {
		try {
			System.err.println("Conectado " + numeroCliente +" (en rojo mensajes en el hilo)");
			OutputStream auxSalida = sCliente.getOutputStream();
			InputStream auxEntrada = sCliente.getInputStream();
			
			DataOutputStream flujoSalida = new DataOutputStream(auxSalida);
			DataInputStream flujoEntrada = new DataInputStream(auxEntrada);
			
			ObjectOutputStream flujoSalidaObjetos = new ObjectOutputStream(auxSalida);
			ObjectInputStream flujoEntradaObjetos = new ObjectInputStream(auxEntrada);
			
			
			flujoSalida.writeUTF("Conexión establecida, introduzca su nombre");
			nombre = flujoEntrada.readUTF();
			
			flujoSalida.writeUTF("Introduzca su apellido");
			apellido = flujoEntrada.readUTF();
			
			flujoSalida.writeUTF("Introduzca su edad");
			edad = flujoEntrada.readInt();
			System.err.println(edad);
			
			Persona persona = new Persona(nombre, apellido, edad);
			flujoSalidaObjetos.writeObject(persona);
			
			sCliente.close();
			
			
			
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
