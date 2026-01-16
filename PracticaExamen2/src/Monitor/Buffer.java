package Monitor;

public class Buffer {
	boolean liberar; 
	public Buffer() {
		
	}
	
	public synchronized void liberar() {
		while(liberar==false) {
			try {
				wait();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		}
		System.err.println("Se ha liberado");
		liberar = false;
		notifyAll();
	}
	
	public synchronized void capturar() {
		while(liberar!=false) {
			try {
				wait();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		}
		System.err.println("Se ha Capturado");
		liberar = true;
		notifyAll();
	}

}
