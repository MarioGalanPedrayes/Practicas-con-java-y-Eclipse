package URLConnection;

import java.io.BufferedReader;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;

public class Main {
	public static void main(String[] args) {
		
		try {
			//En este primer ejemplo lo que obtenemos de la URL simplemente lo presentamos en	pantalla

			URL miUrl = new URL("http://www.ies1.com/");
			URLConnection urlConnection = miUrl.openConnection();
			BufferedReader dis = new BufferedReader(new InputStreamReader(urlConnection.getInputStream()));
			String inputLine;
			while ((inputLine = dis.readLine()) != null) {
					System.out.println(inputLine);
			}
			dis.close();
			
			//Pero también podemos utilizar objetos URL para leer un archivo de texto y almacenarlo en un fichero local Aquí hemos usado el segundo método para abrir el flujo de entrada. Hemos utilizado openStream de la clase URLConnection
			//NO FUNCIONA
			/*URL url = new URL("http://ftp.rediris.es/debian/README.mirrors.txt");
						
			int BytesLeidos;
			byte[] buffer = null;
			String totalBytesLeidos = null;
			//conecta a esa URL
			url.openConnection();
			//Asocia un flujo de entrada a la conexión URL
			InputStream flujoIn = url.openStream();
			//Crea flujo de salida asociado a destino
			FileOutputStream flujoOutFile = new
			FileOutputStream("C://Users/mario/Desktop/fichero.txt");
			//mientras hay bytes
			while ((BytesLeidos = flujoIn.read(buffer)) > 0) {
			//	almacena lo que lee en el buffer
				flujoOutFile.write(buffer, 0, BytesLeidos);
				totalBytesLeidos += BytesLeidos; 
			}
			System.out.println(totalBytesLeidos);
			*/
		} catch (MalformedURLException me) {
			System.out.println("MalformedURLException: " + me);
		} catch (IOException ioe) {
			System.out.println("IOException: " + ioe);
		} 
	}
}
