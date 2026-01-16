package Monitor;

public class Productor extends Thread {

	Buffer datos;
	public Productor(Buffer datos) {
		this.datos = datos;
	}
	public void run() {
		while(true) {
		datos.liberar();
		}
	}
}
