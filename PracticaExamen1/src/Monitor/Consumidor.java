package Monitor;

public class Consumidor extends Thread{
Buffer bf;
	public Consumidor(Buffer bf) {
		this.bf = bf;
	}
	public void run() {
		while(true) {
		bf.Consumir(2);
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		}
	}
}
