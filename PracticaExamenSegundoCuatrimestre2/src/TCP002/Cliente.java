package TCP002;
import java.net.*;
import java.io.*;
public class Cliente {
	
	public Cliente() {
		
		try {
			Socket sCliente = new Socket("localhost", 8000);
			
			OutputStream auxSalida = sCliente.getOutputStream();
			InputStream auxEntrada = sCliente.getInputStream();
			
			DataOutputStream flujoSalida = new DataOutputStream(auxSalida);
			DataInputStream flujoEntrada = new DataInputStream(auxEntrada);
			
			ObjectOutputStream flujoSalidaObjeto = new ObjectOutputStream(auxSalida);
			ObjectInputStream flujoEntradaObjeto = new ObjectInputStream(auxEntrada);
			
			BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
			
			System.out.println(flujoEntrada.readUTF());
			flujoSalida.writeUTF(reader.readLine());
			
			System.out.println(flujoEntrada.readUTF());
			flujoSalida.writeUTF(reader.readLine());
			
			Persona persona = (Persona) flujoEntradaObjeto.readObject();
			
			System.out.println("Nombre " + persona.getNombre() + " apellido " + persona.getApellido());
		}
		catch(Exception e) {
			System.err.println(e.getMessage());
		}
		
	}
	public static void main(String[]args) {
		Cliente cl = new Cliente();
	}

}
