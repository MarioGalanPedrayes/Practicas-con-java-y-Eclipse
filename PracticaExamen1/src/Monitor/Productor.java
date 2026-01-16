package Monitor;

public class Productor extends Thread{

	Buffer bf =  new Buffer();
	public Productor(Buffer bf) {
		this.bf = bf;
	}
	public void run() {
		while(true) {
		bf.Producir(1);
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		}
	}
}
