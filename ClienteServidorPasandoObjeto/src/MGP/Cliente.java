package MGP;

import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.net.Socket;

public class Cliente {
	
	static final String Host = "localhost";
	static final int Puerto=2000;
	
	Persona persona;
	
	String operacionDeseada = "0";
	
	String dineroLeido; 
	public Cliente() {
		
		try{
			//Creo el socket del cliente y me conecto
			Socket sCliente = new Socket( Host , Puerto );
			//Preparo el objeto para recibir los datos (inputStream se utiliza para leer los datos enviados a través de outputstream)
			InputStream aux = sCliente.getInputStream();
			//Creo el flujo de entrada para datos (es necesario un flujo)
			DataInputStream flujo_entrada = new DataInputStream( aux );
			//Leo el mensaje enviado a través de outputStream
			System.out.println( flujo_entrada.readUTF());
			
			//Preparo un objeto output para mandar un mensaje al cliente (output se utiliza para escribir datos)
			OutputStream auxEnvio = sCliente.getOutputStream();
			//Creo el flujo de salida necesario (es necesario un flujo para enviar y recibir datos)
			DataOutputStream flujo_salida= new DataOutputStream( auxEnvio );
			//Para leer por consola
			BufferedReader reader=new BufferedReader(new InputStreamReader(System.in));
			//Envio lo escrito
			flujo_salida.writeUTF(reader.readLine());
			//Leo el mensaje solicitando el apellido
			System.out.println( flujo_entrada.readUTF());
			//Escribo el apellido
			flujo_salida.writeUTF(reader.readLine());
			//Leo el mensaje solicitando el DNI
			System.out.println( flujo_entrada.readUTF());
			//Escribo el dni
			flujo_salida.writeUTF(reader.readLine());
			//Ahora recibimos el objeto persona
			
			ObjectInputStream perEnt = new ObjectInputStream(sCliente.getInputStream());
			persona = (Persona) perEnt.readObject(); //Cast necesario (viene en los apuntes incluso)
			
			//Espero a que me contesten si ha sido correcto el identificador
			System.out.println( flujo_entrada.readUTF());
			/*Si se ha identificado correcto, permito que el cliente siga escuchando*/
			if(persona.getIdentificado() == true) {
				/*Controlaremos que el cliente realice operaciones hasta que desee 
				 * salir de la sesión, que su identificado cambie a false
				 */
				//while(persona.getIdentificado()==true) {
					/*Puedo comprobar que operacion desea realizar o leyendo lo pasado o mediante un atributo de la clase persona
					 * no se cual es mas correcto a nivel teórico, pero como ya he pasado parametros, quiero probar a usar metodos
					 * de la clase persona para realiza operaciones entre el cliente y el servidor
					 */
					
				//Indico la operaciÓn deseada
				operacionDeseada = reader.readLine();
				flujo_salida.writeUTF(operacionDeseada);
					while(!operacionDeseada.equals("4")){
						
						
						switch (operacionDeseada) { 
					    case "1":
					    	//Leemos el saldo actual
					    	System.out.println( flujo_entrada.readUTF());
					    	break;
					    case "2":
					    	//Leo la pregunta de cuanto dinero deseeo depositar
					    	System.out.println( flujo_entrada.readUTF());
					    	//Escribo el dinero que se desee depositar
					    	/*Aquí tuve un problema gordo, estuve unas cuantas horas revisando 
					    	 * porque puse writeUTF en vez de writeFloat, por lo que al intentar
					    	 * leerlo en la clase interaccionCliente lo leia pero daba un valor mucho
					    	 * menor (entiendo que sería un intento de conversion de java para que 
					    	 * no casque, pero al no cascar no me di cuenta del error hasta que 
					    	 * fui dejando trazas.
					    	 */
					    	flujo_salida.writeFloat( Float.parseFloat(reader.readLine()));        
					    	//Leo el resultado
					    	System.out.println( flujo_entrada.readUTF());
					    	break; 
					    case "3" :

					    	//Leo la pregunta de cuanto dinero deseeo retirar
					    	System.out.println( flujo_entrada.readUTF());
					    	
					    	flujo_salida.writeFloat( Float.parseFloat(reader.readLine()));        
					    	//Leo el resultado
					    	System.out.println( flujo_entrada.readUTF());
					    	break;
					    case "4" : //En el caso 4 leo la desconexion
					    	System.out.println( flujo_entrada.readUTF());
					    	break;
					    default:
					    	System.err.println( flujo_entrada.readUTF());
					    	break;
						}
						
						if(!operacionDeseada.equals("4")) {
							//Leemos si desea seguir haciendo mas operaciones
							System.out.println( flujo_entrada.readUTF());
							operacionDeseada = reader.readLine();
							flujo_salida.writeUTF(operacionDeseada);
						}
						
					}
				//}
			}
			//Cierro el cliente
			System.out.println("Cerrando el socket desde el cliente");
			sCliente.close();

		}catch (NumberFormatException e) {
			  System.err.println("Ha introducido un carácter no valido, procediendo a desconexión");
			  
		} 
		catch( Exception e ) {
			System.out.println( e.getMessage() );
			
		}
		
	}
	
	public static void main(String[]args) {
		Cliente cl = new Cliente();
	}
	
	public void asignarPersona(Persona persona) {
		this.persona = persona;
	}

}
