 package PracticaFinal;
public class Runa implements Runnable{

	String name;
	String[]testigosProcesados;
	
	public Runa(String name, String[] testigosProcesados) {
		this.name = name;
		this.testigosProcesados = testigosProcesados;
	}
	@Override
	public void run() {
		
		for(int i = 0; i<testigosProcesados.length; i++) {
			System.out.println("El abogado " + name + " ha procesado el testigo " + testigosProcesados[i]);
		}
	}
	

}
