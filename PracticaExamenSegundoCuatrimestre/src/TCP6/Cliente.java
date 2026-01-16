package TCP6;

import java.net.*;
import java.io.*;

public class Cliente {

	public Cliente() {
	

		try {
			Socket sCliente = new Socket("localhost", 5000);
			
			InputStream auxEntrada = sCliente.getInputStream();
			OutputStream auxSalida = sCliente.getOutputStream();
			
			DataInputStream flujoEntrada = new DataInputStream(auxEntrada);
			DataOutputStream flujoSalida = new DataOutputStream(auxSalida);
			
			ObjectInputStream flujoEntradaObjetos = new ObjectInputStream(auxEntrada);
			ObjectOutputStream flujoSalidaObjetos  = new ObjectOutputStream(auxSalida);
			
			BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
			
			System.out.println(flujoEntrada.readUTF());
			flujoSalida.writeUTF(reader.readLine());
			
			System.out.println(flujoEntrada.readUTF());
			flujoSalida.writeUTF(reader.readLine());
			
			
			Persona personaRecogida = (Persona) flujoEntradaObjetos.readObject();
			
			System.out.println("Soy " + personaRecogida.getNombre() + " " + personaRecogida.getApellidos());
			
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
