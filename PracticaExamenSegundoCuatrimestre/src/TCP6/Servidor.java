package TCP6;
import java.net.*;
public class Servidor {
	
	public Servidor() {
		try {
			
			ServerSocket sServidor =  new ServerSocket(5000);
			
			for(int i = 0; i<9;i++) {
				Socket sCliente = sServidor.accept();
				(new HiloServidor("Cliente numero " + i, sCliente)).start();
			}
		}catch(Exception e) {
			System.err.println(e.getMessage());
		}
	}

	public static void main(String[] args) {
		Servidor sr = new Servidor();
	}

}
