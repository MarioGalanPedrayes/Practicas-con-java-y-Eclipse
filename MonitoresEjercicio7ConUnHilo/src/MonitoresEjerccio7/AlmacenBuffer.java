package MonitoresEjerccio7;

public class AlmacenBuffer implements bufer{

	int cuadrosPintados;
	int cuadrosVendidos;
	boolean procesoPintor = true;
	boolean procesoCliente = false;
	
	public synchronized void  cuadroPintado(int cuadrosPintados) {
		this.cuadrosPintados = cuadrosPintados;
		
		for(int i = 0; i<30; i++) {
			//System.out.println("Iteracion " + i + " del bucle for de pintor");
			
			/*if(cuadrosPintados == 1) {
				
				
			}
			else {*/
				
			//}
			while(procesoPintor == false) {
				//System.out.println("Ha entrado en el bucle de esperar de pintor");
				
				try {
					wait();
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				this.cuadrosPintados++;// System.out.println("HA SUMADOOOOOOOOOOO" + this.cuadrosPintados);
				System.out.println("Se ha pintado un cuadro");
			}
			//System.out.println("Ha seguido en el bucle de esperar de pintor");
			
			if(this.cuadrosPintados == cuadrosPintados) {
				procesoPintor = false;
				procesoCliente = true;
				
			}
			notifyAll();
		}
	}
	
	public synchronized void cuadroVendido(int cuadrosVendidos) {
		this.cuadrosVendidos = cuadrosVendidos;
		
		for(int i = 0; i<30; i++) {
			/*if(cuadrosPintados < 1) {
				System.out.println("Ha entrado a poner a falso en existeCuadro");
				
			}*/
			
			//System.out.println("Hay " +cuadrosPintados + " cuadrosPintados");
			while(procesoCliente==false) {
				//System.out.println("Ha entrado en el bucle de esperar de cliente");
			
				try {
					wait();
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			//System.out.println("Ha seguido en el bucle de esperar de cliente");
			
			
			cuadrosPintados = cuadrosPintados - cuadrosVendidos;
			System.out.println("Se ha vendido un cuadro");
			if(cuadrosPintados == 0) {
				procesoCliente=false;
				procesoPintor=true;
			}
			notifyAll();
			
		}
	}

}
