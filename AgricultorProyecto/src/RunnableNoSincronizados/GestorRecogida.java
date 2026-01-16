package RunnableNoSincronizados;

public class GestorRecogida {
	//Sinceramente, ni esta parte ni la de Threads entiendo muy bien cuales son las especificaciones (se que son modificables), así que lo que haré será, generará
	//sin ningún tipo de control, al generarse un agricultor, el valor de pepinos y melones existentes pasará a 0 para quitarlos de los que estan en parcela
	public static void main(String[]args) {
		Bufer ubicacionCompartida = new BuferNoSincronizado();
		
		//Paso ubicacion compartida y las vueltas que dará como máximo el agricultor
		Thread HiloAgricultor = new Thread(new ConsumidorAgricultor(ubicacionCompartida, 20));
		HiloAgricultor.start();
		
		//Paso ubicación compartida y los melones que se recogeran
		Thread HiloMelones = new Thread(new ProductorMelones(ubicacionCompartida, 10));
		HiloMelones.start();
		
		//Paso ubicación compartida y los pepinos que se recogeran
		Thread HiloPepinos = new Thread(new ProductorPepinos(ubicacionCompartida, 50));
		HiloPepinos.start();
		
	
	}
}
