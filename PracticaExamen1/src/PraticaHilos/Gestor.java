package PraticaHilos;

public class Gestor {
	
	public static void main (String[]args) {
	
		BufferCompartido datos = new BufferCompartido();
		
		for(int i = 0; i < 5; i++) {
			
			SumarArea area = new SumarArea(i, datos, "HiloNº " + i);	
			area.start();
			
		}

	}

}
