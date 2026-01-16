package MonitorSincronizado;

public class BuferSincronizado implements Bufer {
	//Ponemos todas las variables globales con las que trabajaremos
	
	private int pepinosProducidos;
	private int melonesEnLaParcela = 1; //Empieza habiendo un melón
	private int pepinosEnLaParcela = 0; //Empieza habiendo 10 pepinos
	private int melonesProducidos;
	private int numeroRecogida = 0;
	private boolean recogiendo = false; //Si pongo false: comenzará por el agricultor dando una vuelta para recoger; true: comenzará cultivando

	public synchronized void producirPepinos(int pepinosARecoger) {
		//this.pepinosARecoger = pepinosARecoger;
		/*while(!recogiendo) {
			try {
				wait();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}*/
		//He rezonado que, cuando se produce el melón, el agricultor pasa a por la cosecha, pero los pepinos siguen produciendo, en caso de que se deba parar todo de golpe
		//puedes descomentar esta condición, donde cuando el melón se produzca, modificará la condición y se quedará en el wait(), en ese caso, también puedo comentar el
		//sleep del agricultor, ya que lo controlarán sencillamente las condiciones de los pepinos y los melones
				pepinosProducidos++; //Sum de los pepinos producidos
				pepinosEnLaParcela++; //Sum de los pepinos en la parcela actual
				System.out.println("Se ha producido los pepinos, se han producido " + pepinosProducidos + " en total");
				System.out.println("Hay " + pepinosEnLaParcela + " pepinos en la parcela actualmente");

				//Al descomentar el wait, descomentar la modificación de la condición
				/*recogiendo = false;
				notifyAll();*/
			
			
		
		
	}
	public synchronized void producirMelones(int melonesARecoger) {
		//this.pepinosARecoger = pepinosARecoger;
		while(!recogiendo) {
			try {
				wait();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
				melonesProducidos++;
				melonesEnLaParcela++;
				System.out.println("Se ha producido un melón, se han producido " + melonesProducidos + " en total");
				System.out.println("Hay " + melonesEnLaParcela + " melones en la parcela actualmente");
				
				//Como puede recoger varios pepinos en una vuelta, da igual cuantas iteraciones haga en ese bucle
				// pero como solo puede un melon cada vez, en cada iteracion el agricultor debe dar una vuelta para recogida
				recogiendo = false;
				notifyAll();
			
			
		}
		
	
	
	public synchronized void recogidaAgricultor(){
		while(recogiendo) {
			try {
				wait();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
				//Las vueltas para recoger dadas
				numeroRecogida++;
				//Se coge un melón cada vuelta
				melonesEnLaParcela--;
				System.out.println("Se ha recogido un melón");
				//Se recogen todos los pepinos cada vuelta
				pepinosEnLaParcela = 0;
				System.out.println("Se ha recogido todos los pepinos");
				System.out.println("Se han dado " + numeroRecogida + " vueltas para recoger");
				
				//Cuando se acaba de recoger, se vuelve a notificar
				recogiendo = true;
				notifyAll();
			} 
			
		}
		
	
	

