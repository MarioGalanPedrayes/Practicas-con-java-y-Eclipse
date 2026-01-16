package PrimerMonitor;

public class Monitor {
	
	public synchronized int cogerNumero() {
		
		return (int) (Math.random()*100);
		
	}

	public String esPar(int numero) {
		String esPar;
		if(numero%2==0) {
			esPar="si";
		}
		else {
			esPar="no";
		}
		return esPar;
	}
	
}
