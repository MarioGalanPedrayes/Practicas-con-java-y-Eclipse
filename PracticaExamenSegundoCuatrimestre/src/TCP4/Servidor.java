package TCP4;

import java.io.IOException;
import java.net.*;

public class Servidor {
	
	public Servidor() {
		
		try {
			int Puerto = 7000;
			ServerSocket sServidor = new ServerSocket(Puerto);
			
			for(int i = 0; i<9; i++) {
				//Acepto la conexión del cliente, es una operación bloqueante
				Socket sCliente = sServidor.accept();
				(new HiloServidor("Cliente número " + i, sCliente)).start();;
				
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public static void main(String[]argumentos) {
		Servidor sr = new Servidor();
	}

}
