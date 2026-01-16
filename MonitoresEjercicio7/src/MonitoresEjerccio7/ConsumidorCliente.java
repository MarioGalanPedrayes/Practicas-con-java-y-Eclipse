package MonitoresEjerccio7;

public class ConsumidorCliente extends Thread {
	bufer datosCompartidos;
	
	public ConsumidorCliente(bufer datosCompartidos) {
		this.datosCompartidos = datosCompartidos;
	}
	
	public void run() {
		
		datosCompartidos.cuadroVendido(1);
		
	}
}
