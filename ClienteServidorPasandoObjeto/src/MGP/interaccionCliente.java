package MGP;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.net.Socket;

public class interaccionCliente extends Thread{
	
	Socket sCliente;
	String nombre;
	String apellido;
	String DNI;
	String[] usuariosRegistrados;
	boolean usuarioValido = false;
	int  numeroCliente;
	boolean bucleOperaciones = true;
	float dinero;
	String operacionDeseada = "0";
	public interaccionCliente(Socket sCliente, int numeroCliente, String[]usuariosRegistrados) {
		this.sCliente = sCliente;
		this.numeroCliente = numeroCliente;
		this.usuariosRegistrados = usuariosRegistrados;
	}
	
	public void run() {
		try {
			//Preparo un objeto output para mandar un mensaje al cliente (output se utiliza para escribir datos)
			OutputStream auxEnvio = sCliente.getOutputStream();
			//Creo el flujo de salida necesario (es necesario un flujo para enviar y recibir datos)
			DataOutputStream flujo_salida= new DataOutputStream( auxEnvio );
			//Escribo el mensaje deseado
			
			flujo_salida.writeUTF( "Hola cliente " + numeroCliente + ", Introduzca su nombre");
			
			//Creo el auxiliar para recibir mensajes
			InputStream auxRecibo = sCliente.getInputStream();
			//Creo el flujo de entrada para datos (es necesario un flujo)
			DataInputStream flujo_entrada = new DataInputStream(auxRecibo);
			//Leo el mensaje enviado a través de outputStream, que será el nombre)
			nombre = flujo_entrada.readUTF();
			
			flujo_salida.writeUTF( "Saludos " + nombre + ", Introduzca su apellido");
			apellido = flujo_entrada.readUTF();
			
			flujo_salida.writeUTF( "Saludos " + nombre + " " + apellido + ", Introduzca su DNI como identificador");
			DNI = flujo_entrada.readUTF();
			//Creamos el objeto persona
			Persona cliente = new Persona(nombre, apellido, DNI);
			//Creamos el flujo para enviar un objeto (no se usa dataOutputStream)
			ObjectOutputStream outObjeto = new ObjectOutputStream(sCliente.getOutputStream());
			
			
			//Recorremos el array con los DNIs permitidos
			for(int i = 0; i<usuariosRegistrados.length; i++) {
				if(usuariosRegistrados[i].equals(DNI)) {
					cliente.setIdentificado(true); //Decimos que este cliente si se ha identificado
					
				}
				//System.out.println(usuariosRegistrados[i]);
			} 
			/*Pasamos el objeto al cliente para poder realizar las operaciones necesarias*/
			outObjeto.writeObject(cliente);
			if(cliente.getIdentificado() == true) {
				
				flujo_salida.writeUTF( "Bienvenido de vuelta ¿Qué operación desea hacer?"
						+ "\n1. Consultar saldo "
						+ "\n2. Depositar dinero "
						+ "\n3. Sacar dinero "
						+ "\n4. Desconectar");
				//Vemos que operación desea el cliente
				operacionDeseada = flujo_entrada.readUTF();
				
//				System.out.println("El cliente" + numeroCliente +" ha decidido la operación número " + operacionDeseada);
				while(!operacionDeseada.equals("4")){
					
					
					
					switch (operacionDeseada) { 
				    case "1":
				    	//Rescatamos el saldo del cliente
				    	flujo_salida.writeUTF("Su saldo actual es de " + cliente.getSaldoActual());
				    	/*Como redondeo a la hora de sacar y meter dinero, no es necesario
				    	 * que redondee a la hora de sacarlo, porque siempre habrá un número
				    	 * con dos decimales (siempre y cuando el número inicial no tenga más
				    	 * de dos decimales
				    	 */
				    	break;
				    case "2":
				    	//Preguntamos cuando dinero deesa depositar
				    	flujo_salida.writeUTF("¿Cuánto dinero desea depositar?");
				    	dinero = flujo_entrada.readFloat();
				    	System.out.println("Ha introducido " + dinero);

				    	if(dinero <= 0.00) { //¿El dinero introducido es menor que 0?
				    		flujo_salida.writeUTF("No puede meter dígitos negativos");
				    	}
				    	else {
				    		//Si no, se añade
				    		cliente.setSaldoActual((float)(Math.round(dinero * 100d) / 100d)); //Redondeo a dos decimales
				    		flujo_salida.writeUTF("Saldo añadido, su saldo actual es de " + cliente.getSaldoActual());
				    	}
				     break; 
				    case "3" :
				    	//Preguntamos cuando dinero deesa retirar
				    	flujo_salida.writeUTF("¿Cuánto dinero desea retirar?");
				    	dinero = flujo_entrada.readFloat();
				    	System.out.println("Ha introducido " + dinero);

				    	if(dinero <= 0.00) { //¿El dinero introducido es menor de 0?
				    		flujo_salida.writeUTF("No puede meter dígitos negativos");
				    	}
				    	else if(cliente.getSaldoActual() < dinero) { //¿Intenta retirar más dinero del que tiene?
				    		flujo_salida.writeUTF("No dispone de ese saldo, su saldo actual es de " + cliente.getSaldoActual());
				    	}
				    	else {
				    		//Si todo correcto, restamos el dinero del cliente
				    		cliente.setSaldoActual((float)(Math.round(-dinero * 100d) / 100d)); //Redondeo a dos decimales
				    		flujo_salida.writeUTF("Saldo retirado, su saldo actual es de " + cliente.getSaldoActual());
				    	}
				     break;
				    case "4" : //Si solicita desconexión
				    	cliente.setIdentificado(false);
				    	flujo_salida.writeUTF( "Gracias por contactarnos, un saludo, hasta la próxima.");
				    	break;
				    default:  //En cualquier otro caso
				    	/*Uso strings, porque en caso de Ints, al introducir un carácter no válido
				    	 * (Como ocurre con el dinero al depositar o retirar) saltaría una NumberFormatException 
				    	 * exception, desconectando el servidor, por lo que creo que es mejor que, en caso de meter un
				    	 * carácter no válido, sencillamente avise comprobando el String 
				    	 */
				    	flujo_salida.writeUTF( "Carácter no válido");
				    	break;
				  }
					if(!operacionDeseada.equals("4")) { //Si no quiere desconectar
						//Preguntamos si desea mas operaciones
						flujo_salida.writeUTF( "¿Desea más operaciones?"
								+ "\n1. Consultar saldo"
								+ "\n2. Depositar dinero"
								+ "\n3. Sacar dinero"
								+ "\n4. Desconectar");
						operacionDeseada = flujo_entrada.readUTF();
					}
				}
				
				System.out.println("Cerrando el cliente " + numeroCliente);
				//Cerramos el cliente
				sCliente.close();
			}else { //Si el usuario no esta registrado
				flujo_salida.writeUTF( "Lamento decirle que no se ha encontrado el identificador, procedemos a desconexión");
				//Cerramos la conexión del cliente
				sCliente.close();
			}
			
		} 
		catch (IOException e) {

			//e.printStackTrace();
			System.err.println("Se ha intentado leer cuando no se habia escrito");
		}
		
		
	}
}
