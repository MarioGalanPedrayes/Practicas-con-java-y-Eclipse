package MonitoresEjerccio8;

public class ProductorPintor extends Thread{
	
	bufer datosCompartidos;
	
	
	public ProductorPintor(bufer datosCompartidos) {
		this.datosCompartidos = datosCompartidos;
	}
	public void run() {
		for(int i = 0; i<30; i++) {
			datosCompartidos.cuadroPintado(1);
		}
	}
}
