package TCP002;
import java.net.*;
import java.io.*;

public class Servidor {
	
	public Servidor() {
		try {
			ServerSocket sServer = new ServerSocket(8000);
			for(int i=0; i<9;i++) {
				Socket sCliente = sServer.accept();
				(new HiloServidor(sCliente)).start(); 
			}
			
			
		}catch(Exception e) {
			System.err.println(e.getMessage());
		}
	}
	public static void main(String[]args) {
		Servidor sr = new Servidor();
	}

}

/*
 	public Servidor() {
		try {
			
			
		}catch(Exception e) {
			System.err.println(e.getMessage())
		}
	}
	public static void main(String[]args) {
		Servidor sr = new Servidor();
	}
	*/
