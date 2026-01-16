package Monitor;

public class Cliente extends Thread{

	Buffer bf;
	public Cliente(Buffer bf) {
		this.bf = bf;
	}
	public void run() {
		for(int i = 0; i < 15; i++) {
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		bf.comprando();
		}
	}
}
