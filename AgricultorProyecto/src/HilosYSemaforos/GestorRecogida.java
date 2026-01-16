package HilosYSemaforos;

import java.util.concurrent.Semaphore;


public class GestorRecogida {

	public static void main(String[]args) {
		//Buffer para el almacenamientop
		Bufer ubicacionCompartida = new BuferNoSincronizado();
		//booleano para realizar un bucle infinito hasta que el agricultor acabe
		boolean finalizar = false;
		//Controlador de no entrar en variables críticas
		Semaphore mutex = new Semaphore(1);
		//semaforo para los 70 espacios de pepinos
		Semaphore pepinos = new Semaphore(70);
		//semaforo para los melones, es binario porque me da igual cuantos haya, solo puedo coger de 1 en 1
		Semaphore melones = new Semaphore(0);
		//Le paso los semaforos mutex, pepinos, los pepinos iniciales, finalizar y el  ubicacion compartida
		ProductorPepinos hiloPepinos = new  ProductorPepinos(mutex, pepinos, 0, finalizar, ubicacionCompartida);
		//Le paso los semaforos mutex, melones, finalizar y el  ubicacion compartida
		ProductorMelones hiloMelones = new  ProductorMelones(mutex, melones,finalizar, ubicacionCompartida);
		//Le paso los semaforos mutex, pepinos, melones, finalizar y el  ubicacion compartida
		ConsumidorAgricultor hiloAgricultor = new ConsumidorAgricultor(mutex, pepinos, melones, finalizar, ubicacionCompartida);
		
		hiloAgricultor.start();
		hiloPepinos.start();
		hiloMelones.start();
		/*Soy consciente de que tanto los pepinos iniciales y finalizar no lo uso, pero creo que es interesante pasarselo por si en un futuro quiero 
		 * modificar las condificones del bucle o quiero modificar los pepinos que hay inicialmente.
		 */
	}
}
