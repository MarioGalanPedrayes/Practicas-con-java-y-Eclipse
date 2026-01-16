package HilosNoSincronizados;

public class GestorRecogida {
	//Sinceramente, ni esta parte ni la de runnable entiendo muy bien cuales son las especificaciones (se que son modificables), así que lo que haré será, generará
	//Como podemos ver, al no poder sincronizarlo, la salida de los hilos es diferente cada vez, impidiendo gestionar ciertos aspectos del ejercicio
	
	
	public static void main(String[]args) {
		Bufer ubicacionCompartida = new BuferNoSincronizado();
		//Paso ubicacion compartida y las vueltas que dará como máximo el agricultor
		ConsumidorAgricultor agricultor = new ConsumidorAgricultor(ubicacionCompartida, 20);
		//Paso ubicación compartida y los melones que se recogeran
		ProductorMelones melones = new ProductorMelones(ubicacionCompartida, 10);
		//Paso ubicación compartida y los pepinos que se recogeran
		ProductorPepinos pepinos = new ProductorPepinos(ubicacionCompartida, 50);
		
		pepinos.start();
		melones.start();
		agricultor.start();
	}
}
