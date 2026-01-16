package RunnableNoSincronizados;

public class BuferNoSincronizado implements Bufer{

	int melonesTotales = 0;
	int melonesExistentes = 0;
	int pepinosTotales = 0;
	int pepinosExistentes = 0;
	boolean melonProducido = false;
	int vueltasDadas = 0;
	
	int melonesARecoger=0;
	int pepinosARecoger=0;
	public void producirMelones(int melonesARecoger) {
		this.melonesARecoger = melonesARecoger;
		while(melonesTotales!=this.melonesARecoger) {	
				//Melones existentes en la parcela
				melonesExistentes++;
				melonesTotales++;
				System.out.println("Se ha producido un melón, melones totales " + melonesTotales + ", melones en la parcela actualmente " + melonesExistentes);
				
			
		}
		
	}
	
	public void producirPepinos(int pepinosARecoger) {
		this.pepinosARecoger = pepinosARecoger;
		while(pepinosTotales!=this.pepinosARecoger) {	
			
				pepinosExistentes++;
				pepinosTotales++;
				System.out.println("Se ha producido un pepino, pepinos totales producidos " + pepinosTotales + ", pepinos en la parcela actualmente " + pepinosExistentes);
				
			}
	}
	
	public void consumirAgricultor(int vueltasADar) {
		while(vueltasADar!=vueltasDadas) {
			
			vueltasDadas++;
			System.out.println("Se ha recogido la cosecha, vuelta nº " + vueltasDadas);
			pepinosExistentes = 0;
			melonesExistentes = 0;
			
		}
	}
	
}
	


