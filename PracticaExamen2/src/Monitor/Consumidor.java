package Monitor;

public class Consumidor extends Thread {

	Buffer datos;
	public Consumidor(Buffer datos) {
		this.datos = datos;
	}
	public void run() {
		while(true) {
			datos.capturar();
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			}
	}
}
