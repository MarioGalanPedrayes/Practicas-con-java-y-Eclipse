package RunnableNoSincronizados;

public class ConsumidorAgricultor implements Runnable {
	Bufer ubicacionCompartida;
	int vueltasADar;
	public ConsumidorAgricultor(Bufer ubicacionCompartida, int vueltasADar) {
		this.ubicacionCompartida = ubicacionCompartida;
		this.vueltasADar = vueltasADar;
	}
	public void run() {
		
		ubicacionCompartida.consumirAgricultor(vueltasADar);

	}
}
