package TCP5;

import java.io.*;
import java.net.*;
public class Cliente {
	
	public Cliente() {
		try {
			Socket sCliente = new Socket("localhost",5000);
			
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
			
			Persona persona = (Persona) flujoEntradaObjetos.readObject();
			System.out.println("Datos recuperados desde el servidor por el objeto persona");
			System.out.println("Nombre: " + persona.getNombre());
			System.out.println("Apellido: " + persona.getApellido());
			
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
