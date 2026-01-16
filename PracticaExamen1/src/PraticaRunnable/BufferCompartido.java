package PraticaRunnable;

public class BufferCompartido implements Buffer{

	int sumatorio;
	int suma;
	
	public BufferCompartido() {
		
	}
	
	@Override
	public int getSumatorio() {
		
		return sumatorio;
	}

	@Override
	public void CalcularSumatorio(int suma) {
		sumatorio += suma;
	}

}
