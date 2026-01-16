package MonitoresEjerccio8;

import java.util.ArrayList;

public class GestionCuadros {
	
	public static void main(String[]args) {
		bufer ubicacionCompartida = new AlmacenBuffer();
		// crear objetos productor y consumidor
		ProductorPintor productor = new ProductorPintor( ubicacionCompartida );
		ProductorAyudante ayudante = new ProductorAyudante( ubicacionCompartida );
		ConsumidorCliente cliente = new ConsumidorCliente( ubicacionCompartida );
		/*ArrayList<ConsumidorCliente> clientes = new ArrayList<>();
		ArrayList<ProductorPintor> pintor = new ArrayList<>();*/
		productor.start();
		ayudante.start();
		cliente.start();
		/*for(int i = 0; i < 30; i++) {
			pintor.add(new ProductorPintor( ubicacionCompartida ));
			clientes.add(new ConsumidorCliente( ubicacionCompartida ));
			pintor.get(i).start();
			clientes.get(i).start();
		}*/
		//ConsumidorCliente consumidor = new ConsumidorCliente( ubicacionCompartida );
		 // iniciar subproceso productor
	}

}
