package TCP3Objeto;

import java.io.*;
import java.net.*;

public class HiloInteraccionCliente extends Thread{
	String cliente;
	Socket sCliente;
	public HiloInteraccionCliente(Socket sClienteRecibido, String clienteRecibido){
		this.sCliente = sClienteRecibido;
		this.cliente = clienteRecibido;
	}
	
	public void run() {
		
		 
		try {
		System.err.println("Cliente conectado, los mensajes lanzados desde hiloInteraccion serán rojos");
		OutputStream auxSalida = sCliente.getOutputStream();
		InputStream auxEntrada = sCliente.getInputStream();
		
		DataOutputStream flujoSalida = new DataOutputStream(auxSalida);
		DataInputStream flujoEntrada = new DataInputStream(auxEntrada);
	
		ObjectOutputStream flujoSalidaObjeto = new ObjectOutputStream(auxSalida);
		ObjectInputStream flujoEntradaObjeto = new ObjectInputStream(auxEntrada);
		
		
		flujoSalida.writeUTF("Introduzca su nombre");
		String nombre = flujoEntrada.readUTF();
		
		flujoSalida.writeUTF("Introduzca su edad");
		int edad = flujoEntrada.readInt();
		
		Persona persona = new Persona(nombre, edad);
		
		System.err.println("Procedemos a pasarle el objeto persona y recuperar los datos en el cliente");
		flujoSalidaObjeto.writeObject(persona);
		
		sCliente.close();	
		
		
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
