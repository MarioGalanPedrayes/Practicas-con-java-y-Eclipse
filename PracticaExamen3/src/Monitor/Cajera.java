package Monitor;

public class Cajera extends Thread{

	Buffer bf;
	public Cajera(Buffer bf) {
		this.bf = bf;
	}
	public void run() {
		for(int i = 0; i < 15; i++) {
		bf.pagando();
		}
	}
}
