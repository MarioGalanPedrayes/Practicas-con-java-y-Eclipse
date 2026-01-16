package TCP6;
import java.io.*;
import java.net.*;

public class HiloServidor extends Thread{
	
	String numeroCliente;
	Socket sCliente;
	
	String nombre;
	String apellidos;
	public HiloServidor(String numeroClienteRecibido, Socket sClienteRecibido) {
		this.numeroCliente = numeroClienteRecibido;
		this.sCliente = sClienteRecibido;
	}
	
	public void run() {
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
			apellidos = flujoEntrada.readUTF();
			
			Persona persona = new Persona(nombre, apellidos);
			flujoSalidaObjetos.writeObject(persona);

			sCliente.close();
		}catch (Exception e){
			System.err.println(e.getMessage());
		}
	}

}
