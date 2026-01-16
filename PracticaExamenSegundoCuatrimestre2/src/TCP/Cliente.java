package TCP;

import java.io.*;
import java.net.*;
public class Cliente {
	public Cliente() {
		try {
			
			Socket sCliente = new Socket("localhost", 8000);
			
			InputStream auxEntrada = sCliente.getInputStream();
			OutputStream auxSalida = sCliente.getOutputStream();
			
			DataInputStream flujoEntrada = new DataInputStream(auxEntrada);
			DataOutputStream flujoSalida = new DataOutputStream(auxSalida);
			
			ObjectOutputStream flujoSalidaObjetos = new ObjectOutputStream(auxSalida);
			ObjectInputStream flujoEntradaObjetos = new ObjectInputStream(auxEntrada);
			
			
			BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
			
			System.out.println( flujoEntrada.readUTF());
			flujoSalida.writeUTF(reader.readLine());
			
			System.out.println( flujoEntrada.readUTF());
			flujoSalida.writeUTF(reader.readLine());
			
			Persona persona = (Persona) flujoEntradaObjetos.readObject();
			
			System.out.println("Object recodigo de servidor,"
					+ "\n nombre: " + persona.getNombre()
					+ "\n Apellido: " + persona.getApellido());
			
			sCliente.close();
		}
		catch(Exception e) {
			System.err.println(e.getMessage());
		}
	}
	public static void main(String[]args) {
		Cliente cl = new Cliente();
	}
}
