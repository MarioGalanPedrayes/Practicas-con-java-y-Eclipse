package TCP2Hilo;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {

	public Servidor() {
		int puerto = 2000;
		
		try {
			ServerSocket sServer = new ServerSocket(puerto);
			
			for(int i = 1; i<9;i++) {
				Socket socket = sServer.accept();
				(new hiloServidor(socket, "Cliente número " + i)).start();
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	public static void main (String[]args) {
		Servidor sr = new Servidor();
	}
}
