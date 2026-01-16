package TCP2;
import java.net.*;
import java.util.Set;
import java.io.*;
public class Servidor {

public Servidor() {
		try {
			ServerSocket ser = new ServerSocket(8000);
			Socket sCliente = ser.accept();
			
			InputStream auxEntrada = sCliente.getInputStream();
			OutputStream auxSalida = sCliente.getOutputStream();
			
			DataInputStream flujoEntrada = new DataInputStream(auxEntrada);
			DataOutputStream flujoSalida = new DataOutputStream(auxSalida);
			
			flujoSalida.writeUTF("Se ha conectado");
			System.out.println(flujoEntrada.readUTF());
		}
		catch(Exception e) {
			System.err.print(e.getMessage());
		}
	}
	public static void main(String[]args) {
		Servidor sr = new Servidor();
		
	}
	

/*public Servidor() {
		try {
			
		}
		catch(Exception e) {
			System.err.print(e.getMessage());
		}
	}
	public static void main(String[]args) {
		Servidor sr = new Servidor();
		
	}*/



}
