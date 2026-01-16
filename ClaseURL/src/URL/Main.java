package URL;

//Imports necesarios
import java.net.URL;
import java.net.MalformedURLException;

public class Main {
	public static void main(String[] args) {
		URL aURL = null;
		try {
			aURL = new URL("http://www.ies1.com:80/novedades/index.php#nuevo");
			System.out.println("protocol = " + aURL.getProtocol());
			System.out.println("host = " + aURL.getHost());
			System.out.println("filename = " + aURL.getFile());
			System.out.println("port = " + aURL.getPort());
			System.out.println("ref = " + aURL.getRef());
		} catch (MalformedURLException e) {
			System.out.println("MalformedURLException: " + e);
		}
	}
}
