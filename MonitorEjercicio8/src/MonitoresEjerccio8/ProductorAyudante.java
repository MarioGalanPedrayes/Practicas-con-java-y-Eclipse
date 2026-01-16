package MonitoresEjerccio8;

public class ProductorAyudante extends Thread{
	
	bufer datosCompartidos;
	
	public ProductorAyudante(bufer datosCompartidos) {
		this.datosCompartidos = datosCompartidos;
	}
	
	public void run() {
		for(int i = 0; i<30; i++) {
			datosCompartidos.cuadroPintadoAyudante(1);
		}
		
	}

}
