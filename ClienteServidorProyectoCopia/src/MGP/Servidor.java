package MGP;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {
	
	static final int Puerto=2000;
	String usuariosRegistrados[];
	
	int nCli = 0;
	boolean reconocido;
	public static void main(String[]args) {
		
		Servidor sd = new Servidor();

	}
	
	
	public Servidor() {
		usuariosRegistrados = new String[5];
		//Método para rellenar el array y no hacerlo a mano
		for(int i = 0; i<usuariosRegistrados.length; i++) {
			usuariosRegistrados[i] = Integer.toString(11111111 * i);
			//System.out.println(usuariosRegistrados[i]);
			/*Datos válidos para comprobar:
			 * 0
			 * 11111111
			 * 22222222
			 * 33333333
			 * 44444444
			 */
		} //Para las comprobaciones cogeré el 0 por facilidad
		
		try {
			// Inicio la escucha del servidor en un determinado puerto
			//Creamos el socket e indicamos que el servidor está escuchando
			ServerSocket skServidor = new ServerSocket(Puerto);
			System.out.println("Version 0.2 en puerto " + Puerto );
			//for ( int nCli = 0; nCli < 3; nCli++) { // atiende a 3 clientes
			while(true) { //Bucle infinito para atender de forma infinita
				nCli++;
				
				/*Esta operación es bloqueante, lo que quiere decir que hasta que no se conecte un cliente, la
				 * ejecución no avanza
				 */
				Socket sCliente = skServidor.accept();
				OutputStream auxEnvio = sCliente.getOutputStream();
				//Creo el flujo de salida necesario (es necesario un flujo para enviar y recibir datos)
				DataOutputStream flujo_salida= new DataOutputStream( auxEnvio );
				
				
				InputStream auxRecibo = sCliente.getInputStream();
				//Creo el flujo de entrada para datos (es necesario un flujo)
				DataInputStream flujo_entrada = new DataInputStream(auxRecibo);
				//Leo el mensaje enviado a través de outputStream, que será el nombre)
				
				//Escribo el mensaje deseado
				
				flujo_salida.writeUTF( "Hola cliente " + nCli + ", Introduzca su DNI");
				
				Cuentas cuenta = new Cuentas();
				
				opcionesEIdentificacion identificador = new opcionesEIdentificacion();
		
				
				/*La idea de crear el hilo es para que si quieren conectarse más de un cliente
				 * a la vez pueda hacerlo
				 */
				
					(new interaccionCliente(sCliente, nCli, cuenta, identificador, flujo_entrada, flujo_salida)).start();;	
				
	
			}
		}catch( Exception e ) {
			System.out.println("Ha ocurrido un error: " +  e.getMessage() );
		}
	
	
	}

}
