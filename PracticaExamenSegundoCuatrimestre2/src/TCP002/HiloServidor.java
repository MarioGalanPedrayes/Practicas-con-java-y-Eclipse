package TCP002;
import java.net.*;
import java.io.*;
public class HiloServidor extends Thread{
	Socket sCliente;
	String nombre;
	String apellido;
	public HiloServidor(Socket sCliente) {
		this.sCliente = sCliente;
	}
	
	public void run() {
		try {
			OutputStream auxSalida = sCliente.getOutputStream();
			InputStream auxEntrada = sCliente.getInputStream();
			
			DataOutputStream flujoSalida = new DataOutputStream(auxSalida);
			DataInputStream flujoEntrada = new DataInputStream(auxEntrada);
			
			ObjectOutputStream flujoSalidaObjeto = new ObjectOutputStream(auxSalida);
			ObjectInputStream flujoEntradaObjeto = new ObjectInputStream(auxEntrada);
			
			flujoSalida.writeUTF("Escriba nombre");
			nombre = flujoEntrada.readUTF();
			flujoSalida.writeUTF("Escriba apellido");
			apellido = flujoEntrada.readUTF();
			
			Persona persona = new Persona(nombre, apellido);
			flujoSalidaObjeto.writeObject(persona);
			
		}
		catch(Exception e) {
			System.err.println(e.getMessage());
		}
	}
}
