package Monitor;

public class Buffer {
	
	int informes = 0;
	
	public synchronized void recibirInformes() {
		while(informes>5) {
			try {
				wait();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}		
		}
	
		informes++;
		notifyAll();
	}
	
	public synchronized void procesarInformes() {
		while(informes==0) {
			try {
				wait();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}		
		}
		informes--;
		notifyAll();
	}
	


}
