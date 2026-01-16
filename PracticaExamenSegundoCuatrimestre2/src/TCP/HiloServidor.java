package TCP;
import java.net.*;
import java.io.*;
public class HiloServidor extends Thread{
	Socket sCliente;
	
	public HiloServidor(Socket sCliente) {
		this.sCliente = sCliente;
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
			
			String nombre;
			String apellido;
			
			flujoSalida.writeUTF("HA CONECTADO, ESCRIBA SU NOMBRE");
			nombre = flujoEntrada.readUTF();
			
			flujoSalida.writeUTF("Escriba su apellido");
			apellido = flujoEntrada.readUTF();
			
			Persona persona = new Persona(nombre, apellido);
			
			flujoSalidaObjeto.writeObject(persona);
			
			sCliente.close();
		}
		catch(Exception e) {
			System.err.println(e.getMessage());
		}
	}
}
