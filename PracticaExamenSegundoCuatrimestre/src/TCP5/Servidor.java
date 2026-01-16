package TCP5;

import java.io.*;
import java.net.*;

public class Servidor {

	public Servidor() {
		int Puerto = 5000;
		try {
			ServerSocket sServidor = new ServerSocket(Puerto);
			
			for(int i = 0; i<9; i++) {
				Socket sCliente = sServidor.accept();
				(new HiloServidor("Cliente número " + i, sCliente)).start();
				System.err.println("--Mensaje servidor: Cliente conectado--");
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public static void main(String[]args) {
		Servidor sr = new Servidor();
	}
}
