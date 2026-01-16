package MonitoresEjerccio8;

public class ConsumidorCliente extends Thread {
	bufer datosCompartidos;
	
	public ConsumidorCliente(bufer datosCompartidos) {
		this.datosCompartidos = datosCompartidos;
	}
	
	public void run() {
		for(int i = 0; i<60; i++) {
			datosCompartidos.cuadroVendido(1);
		}
		
	}
}
