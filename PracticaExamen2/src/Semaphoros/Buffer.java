package Semaphoros;

public class Buffer {
	
	int total;
	int contador;

	public Buffer(int total) {
		this.total = total;
	}

	public void ConsumirTotal(int resta) {
		System.out.println("Se ha producido la resta");
		total -= resta;
	}
	public void ProducirTotal(int suma) {
		System.out.println("Se ha producido la suma");
		total += suma;
	}
	
	public int getTotal() {

		return total;
	}
	public int getContador() {
		return contador;
	}
	public void setContador() {
		contador++;
	}

}
	
