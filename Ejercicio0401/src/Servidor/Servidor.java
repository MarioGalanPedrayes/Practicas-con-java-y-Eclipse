package Servidor;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

//Clase servidor que atiende a un cliente para decirle si un n�mero es par o es impar
public class Servidor {

	//Puerto por el que el servidor escuchar� al cliente
	static final int PORT=2000;
	
	//M�todo principal del servidor (lanzara a su propio constructor)
	public static void main(String[] args) throws IOException {
		new Servidor();
	
	}
	
	//Constructor del servidor
	public Servidor() throws IOException
	{
		//Creamos el socket por el que el servidor se mantendr� a la escucha de clientes
		ServerSocket skServidor = new ServerSocket(PORT); //El puerto en este caso vale 2000, que se le da valor al inicio de la clase
		
		//Escribe por pantalla el puerto al que va a escuchar
		System.out.println("Puerto de escucha del servidor: "+PORT);
		
		
		
		//El servidor atender� clientes de forma indefinida (en este caso hasta 8)
		for (int i=1;i<8;i++)
		{
			//El servidor escuchar� aqu� a un potencial cliente
			Socket sCliente = skServidor.accept(); //Llega un cliente, y avanza			
			//Escribe por pantalla a que cliente est� atendiendo
			System.out.println("Atendiendo al cliente n�: "+i);
			
			//Cuando termine la escucha, lanzar� un hilo para atenderlo
			new Hilo(sCliente,i).start();
		}
	}
	
}
