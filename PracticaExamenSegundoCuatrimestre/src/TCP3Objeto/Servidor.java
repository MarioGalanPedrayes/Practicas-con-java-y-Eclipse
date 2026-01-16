package TCP3Objeto;

import java.io.IOException;
import java.io.*;
import java.net.*;

public class Servidor {

	public Servidor() {
		int puerto = 2000;
		
		
		try {
			ServerSocket  sServidor = new ServerSocket(puerto);;
			for(int i = 0; i<9;i++) {
				
				Socket sCliente = sServidor.accept();
				(new HiloInteraccionCliente(sCliente, "Cliente número " + i)).start();
			}
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}
	
	public static void main(String[]args) {
		Servidor sr =  new Servidor();
	}
}
