package HilosNoSincronizados;

public class ConsumidorAgricultor extends Thread {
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
