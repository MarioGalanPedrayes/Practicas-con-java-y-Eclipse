package MonitoresEjerccio7;

public class AlmacenBuffer implements bufer{

	int cuadrosPintados;
	int cuadrosVendidos;
	boolean procesoPintor = true;
	boolean procesoCliente = false;
	
	public synchronized void  cuadroPintado(int cuadrosPintados) {
		this.cuadrosPintados = cuadrosPintados;
		
		//for(int i = 0; i<30; i++) {
			//System.out.println("Iteracion " + i + " del bucle for");
			
			if(cuadrosPintados == 1) {
				
				procesoPintor = false;
				procesoCliente = true;
			}
			else {
				cuadrosPintados++;
				System.out.println("Se ha guardado un cuadro");
			}
			while(procesoPintor == false) {
				
				
				try {
					wait();
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			
			
			}
			notifyAll();
		//}
	}
	
	public synchronized void cuadroVendido(int cuadrosVendidos) {
		this.cuadrosVendidos = cuadrosVendidos;
		
		
		if(cuadrosPintados < 1) {
			System.out.println("Ha entrado a poner a falso en existeCuadro");
			procesoCliente=false;
			procesoPintor=true;
		}
		
		System.out.println("Hay " +cuadrosPintados + " cuadrosPintados");
		while(procesoCliente==false) {
			System.out.println("Ha entrado en el bucle de esperar");
		
			try {
				wait();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		System.out.println("Antes de comprar hay " + cuadrosPintados);
		cuadrosPintados = cuadrosPintados - cuadrosVendidos;
		System.out.println("Despues de comprar hay " + cuadrosPintados);
		notifyAll();
		
	}

}
