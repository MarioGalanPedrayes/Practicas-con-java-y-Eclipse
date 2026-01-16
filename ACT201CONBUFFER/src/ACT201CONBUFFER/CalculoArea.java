package ACT201CONBUFFER;

public class CalculoArea {
	
	public static void main( String [] args ){
		
		Bufer ubicacionCompartida = new BuferNoSincronizado();
		
		// crear objetos productor y consumidor
		Area area = new Area( ubicacionCompartida, new int[] {10, 12, 0 } ); 
		Area area2 = new Area(ubicacionCompartida, new int[] {8, 12, 1 });
		Area area3 = new Area(ubicacionCompartida, new int[] {6, 5, 1 });
		Area area4 = new Area(ubicacionCompartida, new int[] {2, 5, 0 });
		
		ResultadoArea resultado = new ResultadoArea( ubicacionCompartida );
		
		area.start(); // iniciar subproceso calculararea 
		area2.start(); // iniciar subproceso calculararea 
		area3.start(); // iniciar subproceso calculararea 
		area4.start(); // iniciar subproceso calculararea 
		
		resultado.start(); // iniciar subproceso devolver area

		
	}

}
