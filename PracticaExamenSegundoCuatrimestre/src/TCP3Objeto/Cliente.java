package TCP3Objeto;

import java.io.IOException;
import java.io.*;
import java.net.*;

public class Cliente {
	public Cliente() {
		
		try {
			Socket sCliente = new Socket("localhost", 2000);
			
			InputStream auxEntrada = sCliente.getInputStream();
			OutputStream auxSalida = sCliente.getOutputStream();
			
			DataInputStream flujoEntrada = new DataInputStream(auxEntrada);
			DataOutputStream flujoSalida = new DataOutputStream(auxSalida);
			ObjectOutputStream flujoSalidaObjetos = new ObjectOutputStream(auxSalida);
			ObjectInputStream flujoEntradaObjetos = new ObjectInputStream(auxEntrada);
			
			BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
			//Nombre
			System.out.println(flujoEntrada.readUTF());
			flujoSalida.writeUTF(reader.readLine());
			//Edad
			System.out.println(flujoEntrada.readUTF());
			flujoSalida.writeInt(Integer.parseInt(reader.readLine()));
			
			Persona personaRecibida = (Persona) flujoEntradaObjetos.readObject();
			System.out.println("Me llamo " +personaRecibida.getNombre() + " y tengo " + personaRecibida.getEdad());
			sCliente.close();
		} catch (UnknownHostException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public static void main(String[]args) {
		Cliente cl = new Cliente();
	}

}
