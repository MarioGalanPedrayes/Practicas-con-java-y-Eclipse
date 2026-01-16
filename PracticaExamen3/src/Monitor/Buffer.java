package Monitor;

public class Buffer {
	Boolean turnoCajera = true;
	
	public Buffer() {
		
	}

	public synchronized void comprando() {
		while(turnoCajera == false) {
			try {
				wait();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		System.out.println("El cliente esta comprando");
		turnoCajera = false;
		notifyAll();
	}
	public synchronized void pagando() {
		while(turnoCajera == true) {
			try {
				wait();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		System.out.println("Se esta pagando");
		turnoCajera = true;
		notifyAll();
	}
	
}
