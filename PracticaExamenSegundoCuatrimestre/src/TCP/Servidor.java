package TCP;
import java.net.*;
import java.io.*;
public class Servidor {

	public Servidor() {
		try {
			ServerSocket sServidor = new ServerSocket(8000);
			Socket sCliente = sServidor.accept();
			
			InputStream auxEntrada = sCliente.getInputStream();
			OutputStream auxSalida = sCliente.getOutputStream();
			
			DataInputStream flujoEntrada = new DataInputStream(auxEntrada);
			DataOutputStream flujoSalida = new DataOutputStream(auxSalida);
			
			flujoSalida.writeUTF("Escriba algo");
			System.out.println( flujoEntrada.readUTF());
			
		}catch(Exception e){
			System.err.println("ERORR ");
		}
	}
	public static void main(String[]args) {
		Servidor sr = new Servidor();
	}
}
