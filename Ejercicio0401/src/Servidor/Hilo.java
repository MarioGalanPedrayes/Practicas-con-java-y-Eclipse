package Servidor;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

//Clase hilo dónde el servidor atiende al cliente

public class Hilo extends Thread {
	
	//Socket por el que se está atendiendo al cliente
	Socket sCliente;
	//numero de cliente
	int nCli;
	
	//Constructor de la clase
	public Hilo(Socket socket,int numCli)
	{
		sCliente=socket;
		nCli=numCli;
	}
	
	//Método run de la clase, dónde se atenderá al cliente
	public void run()
	{
		try {
		System.out.println("Sirvo al cliente " + nCli);
		OutputStream aux = sCliente.getOutputStream();
		DataOutputStream flujo_salida= new DataOutputStream( aux );
		flujo_salida.writeUTF( "Hola cliente " + nCli );
		sCliente.close();
			
			//Cerramos el socket
			sCliente.close();
		}
		catch(Exception e)
		{
			System.out.println("Error al comunicarse con el cliente");
			
			//Cerramos el socket
			try {
				sCliente.close();
			} catch (IOException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		}
		
		
	}

}


