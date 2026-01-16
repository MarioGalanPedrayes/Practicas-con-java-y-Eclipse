
package InetAdress;

//Imports necesarios
import java.net.InetAddress;
import java.net.UnknownHostException;

public class Main {

	public static void main(String[]args) { //Red Local
		//Obtiene el objeto InetAddress de localhost
		try {
			InetAddress objetoLocalhost = InetAddress.getByName("localhost");
			System.out.println("IP de localhost:");
			System.out.println(objetoLocalhost.getHostAddress());
			//obtiene dirección de mi Equipo-- puedo utilizar: getLocalHost() o getByName("nombredemiEquipo")
			InetAddress MiEquipoLan = InetAddress.getLocalHost();
			
			System.out.println("\nNombre de mi Equipo en la red local:");
			System.out.println(MiEquipoLan.getHostName());
			System.out.println("\nIP de mi Equipo en la red local:");
			System.out.println(MiEquipoLan.getHostAddress());
			
			//En INTERNET
			//Obtener objeto InetAddress de www.ies1.com
			InetAddress objetoIes1_1 = InetAddress.getByName("www.ies1.com");
			//Obtener objeto InetAddress de ftp.rediris.es
			InetAddress objetoIes1_2 = InetAddress.getByName("ftp.rediris.es");
			
			//Obtiene y muestra la IP del nombre de dominio
			System.out.println("\nIP de www.ies1.com:");
			System.out.println(objetoIes1_1.getHostAddress());
			System.out.println("\nIP de ftp.rediris.es:");
			System.out.println(objetoIes1_2.getHostAddress());
			
			//encapsula google
			InetAddress[] matrizAddress = InetAddress.getAllByName("google.com");
			//Obtiene y muestras todas las IP asociadas a ese host
			System.out.println("\nImprime todas las IP disponibles para google.com: ");
			for (int i = 0; i < matrizAddress.length; i++) {
				System.out.println(matrizAddress[i].getHostAddress());
			}
		} catch (UnknownHostException e) {
			e.printStackTrace();
		}
	}
}
