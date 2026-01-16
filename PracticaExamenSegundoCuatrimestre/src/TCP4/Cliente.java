package TCP4;

import java.io.*;
import java.net.*;

public class Cliente {
	
	public Cliente() {
		Socket sCliente;
		try {
			sCliente = new Socket("localhost", 7000);
			System.out.println("Conectado (mensajes en blanco desde el cliente)");
			OutputStream auxSalida = sCliente.getOutputStream();
			InputStream auxEntrada = sCliente.getInputStream();
			
			DataOutputStream flujoSalida = new DataOutputStream(auxSalida);
			DataInputStream flujoEntrada = new DataInputStream(auxEntrada);
			
			ObjectOutputStream flujoSalidaObjetos = new ObjectOutputStream(auxSalida);
			ObjectInputStream flujoEntradaObjetos = new ObjectInputStream(auxEntrada);
		
			BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
			
			System.out.println(flujoEntrada.readUTF());
			flujoSalida.writeUTF(reader.readLine());
			System.out.println(flujoEntrada.readUTF());
			flujoSalida.writeUTF(reader.readLine());
			System.out.println(flujoEntrada.readUTF());
			flujoSalida.writeInt(Integer.parseInt(reader.readLine()));
			
			Persona persona = (Persona) flujoEntradaObjetos.readObject();
			System.out.println("Objeto recuperado desde el servidor, nombre " + persona.getNombre() + " apellido " + persona.getApellido() + " edad " + persona.getEdad());
			sCliente.close();
		} catch (IOException | ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
		
	
	public static void main(String[]args) {
		Cliente cl = new Cliente();
	}

}
