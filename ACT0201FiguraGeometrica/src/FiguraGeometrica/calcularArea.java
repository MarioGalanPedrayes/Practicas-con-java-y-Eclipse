package FiguraGeometrica;

/*import java.util.ArrayList;
import java.util.List;*/

public class calcularArea extends Thread{/*
	private int base;
	private int altura;
	private int figura;
	private int area;

	public void run(int base, int altura, int figura){
		
		this.base = base;
		this.altura = altura;
		this.figura = figura;

		if(figura == 0) { //Quiere decir que es un triangulo
			
			area = (base*altura)/2;
			
		}
		else if(figura == 1) { //Quiere decir que es un cuadrado o rectangulo
			
			area = base*altura;
			
		}
		System.out.println("El area de la figura es " + area);
		
	}*/
	private int area = 1;
	private int figura[];
	//private Bufer ubicacionCompartida;

	public  calcularArea(int [] figura) {
		
		this.figura = figura;
	}

	public void run(){
//		List<String> sumatorio_areas = new ArrayList<String>();
		for (int i = 0; i < this.figura.length; i++){ //Recorro el array que envie con los datos
			this.esperarXsegundos(this.figura[i]); 
			if(i != 2) {

				area *= this.figura[i];
				//System.out.println("El area de la figura es " + area + "  figura[i] vale " +  figura[i] + " i vale " + i);
				
			}
			if(i==2 && this.figura[i]== 0) { //Si esta en la ultima posición y es un 0, significa que es un triangulo, por lo que se debe dividir.
				
				area = area/2;
				
			}
		//	ubicacionCompartida.establecer(area);
		}
		/*sumatorio_areas.add(String.valueOf(area)); He intentado ir guardando los valores pero al ser procesos distintos no encuentro la forma
		System.out.println(sumatorio_areas);*/

		System.out.println("El area de la figura es " + area)	;

	}
	
	/*private void esperarXsegundos(int segundos) { //DESCOMENTAR ESTE METODO PARA QUE VAYA EN FUNCION DEL AREA
		try {
			Thread.sleep(segundos*100);
		} catch (InterruptedException ex) {
			Thread.currentThread().interrupt();
		}
	}*/
	
	private void esperarXsegundos(int segundos) { //DESCOMENTAR ESTE METODO PARA QUE VAYA ALEATORIO
		try {
			Thread.sleep((long) (Math.random()*100));
		} catch (InterruptedException ex) {
			Thread.currentThread().interrupt();
		}
	}
	
		
	
	
}
