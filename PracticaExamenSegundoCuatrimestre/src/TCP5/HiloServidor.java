package TCP5;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.*;
import java.net.*;

public class HiloServidor extends Thread{
	public String numeroCliente;
	public Socket sCliente;
	
	public String nombre;
	public String apellido;
	public HiloServidor(String numeroCliente, Socket sClienteRecibido) {
		this.numeroCliente = numeroCliente;
		this.sCliente = sClienteRecibido;
	}
	public void run(){
		
		try {
			OutputStream auxSalida = sCliente.getOutputStream();
			InputStream auxEntrada = sCliente.getInputStream();
			
			DataOutputStream flujoSalida = new DataOutputStream(auxSalida);
			DataInputStream flujoEntrada = new DataInputStream(auxEntrada);
			
			ObjectOutputStream flujoSalidaObjetos = new ObjectOutputStream(auxSalida);
			ObjectInputStream flujoEntradaObjetos = new ObjectInputStream(auxEntrada);
			
			flujoSalida.writeUTF("Introduzca el nombre");
			nombre = flujoEntrada.readUTF();
			
			flujoSalida.writeUTF("Introduzca el apellido");
			apellido = flujoEntrada.readUTF();
			
			Persona persona = new Persona(nombre, apellido);
			flujoSalidaObjetos.writeObject(persona);
			sCliente.close();
		}
		catch(Exception e) {
			e.printStackTrace();
		}
			
	}
}
