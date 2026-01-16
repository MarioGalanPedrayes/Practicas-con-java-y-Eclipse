package ACT201CONBUFFER;

public class Area extends Thread {
	
	private Bufer ubicacionCompartida;
	private int area = 1;
	private int figura[];
	
	public Area( Bufer compartido, int [] figura ) {
		super( "Area" );
		ubicacionCompartida = compartido;
		this.figura = figura;}
	
	// almacenar valores de 1 a 4 en ubicacionCompartida 
	public void run(){
//			List<String> sumatorio_areas = new ArrayList<String>();
			for (int i = 0; i < this.figura.length; i++){ //Recorro el array que envie con los datos
				this.esperarXsegundos(this.figura[i]); 
				if(i != 2) {

					area *= this.figura[i];
					//System.out.println("El area de la figura es " + area + "  figura[i] vale " +  figura[i] + " i vale " + i);
					
				}
				if(i==2 && this.figura[i]== 0) { //Si esta en la ultima posición y es un 0, significa que es un triangulo, por lo que se debe dividir.
					
					area = area/2;
					
				}
				//System.out.println("El area de la figura es " + area);

		
			}

			ubicacionCompartida.establecer(area);

		}
		
		
		
		private void esperarXsegundos(int segundos) { //DESCOMENTAR ESTE METODO PARA QUE VAYA ALEATORIO
			try {
				Thread.sleep((long) (Math.random()*100));
			} catch (InterruptedException ex) {
				Thread.currentThread().interrupt();
			}
		}
		
} // fin de la clase Productor
