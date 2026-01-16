package MonitoresEjerccio7;

public class ProductorPintor extends Thread{
	
	bufer datosCompartidos;
	
	
	public ProductorPintor(bufer datosCompartidos) {
		this.datosCompartidos = datosCompartidos;
	}
	public void run() {
		
		datosCompartidos.cuadroPintado(1);
		
	}
}
