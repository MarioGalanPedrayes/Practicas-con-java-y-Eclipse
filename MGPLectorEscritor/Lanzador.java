package FiguraGeometrica;

import java.util.Scanner;

public class Lanzador {
	
/* He intentado realizar el ejercicio solicitandolo por teclado, pero no se me ocurre como aplicarlo con hilos
	public static void main (String[]args) {
		int altura;
		int base;
		int figura;
		
		calcularArea area = new calcularArea();
		
		 Scanner entradaEscaner = new Scanner (System.in);
		 System.out.println ("Por favor introduzca la altura");
	     altura = entradaEscaner.nextInt(); //Pedimos altura por pantalla
	     System.out.println ("Por favor introduzca la base");
	     base = entradaEscaner.nextInt(); //Pedimos altura por pantalla
	     System.out.println ("Por favor introduzca 0 para calcular el area de un triangulo y 1 para la de un cuadrado o rectangulo");
	     figura = entradaEscaner.nextInt(); //Pedimos figura por pantalla
	     
	     area.run(base, altura, figura);

	}
*/

	
	public static void main (String[]args) {
		 
		//Bufer ubicacionCompartida = new BuferNoSincronizado();
		 
		calcularArea area1 = new calcularArea(new int[] {10, 12, 0 });
		calcularArea area2 = new calcularArea(new int[] {8, 12, 1 });
		calcularArea area3 = new calcularArea(new int[] {6, 5, 1 });
		calcularArea area4 = new calcularArea(new int[] {2, 5, 0 });
		
		area1.start();
		area2.start();
		area3.start();
		area4.start();	 //Como podemos ver, esta es la ultima en lanzarse, pero saldra la primera (en caso que este activo el primer metodo con el sleep)
						//, ya que el sleep va en funcion del area, y en su caso es la mas pequeña
		//System.out.println("La suma total del area " + ubicacionCompartida.obtener());
		/*sumatorio_areas += area2.run();
		sumatorio_areas += area3.run();
		sumatorio_areas += area4.run());*/
		//System.out.println("El sumatorio de areas (area de la figura total) es " + sumatorio_areas);
		

	}
}
