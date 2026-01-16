package MonitorSincronizado;

public class GestorRecogida {

	public static void main (String[]args) {
		Bufer ubicacionCompartida = new BuferSincronizado();
		//Paso la ubicacióm compartida y los pepinos que se produciran
		ProductorPepinos pepinos = new ProductorPepinos(ubicacionCompartida, 5);
		//Paso la ubicacióm compartida y los melones que se produciran
		ProductorMelones melones = new ProductorMelones(ubicacionCompartida, 2);
		
		//Paso la ubicación compartida y las vueltas que dará el agricultor como límite (si se queda sin comida por cosechar, finalizará antes)
		ConsumidorAgricultor agricultor = new ConsumidorAgricultor(ubicacionCompartida, 15);
		
		pepinos.start();
		melones.start();
		agricultor.start();
	}
}
