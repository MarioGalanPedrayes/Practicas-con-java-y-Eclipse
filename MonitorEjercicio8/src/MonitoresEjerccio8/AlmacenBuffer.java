package MonitoresEjerccio8;

public class AlmacenBuffer implements bufer{

	int cuadrosPintados;
	int cuadrosVendidos;
	boolean procesoPintor = false;
	boolean procesoCliente = true;
	int turno = 0; 
	int contadorCuadrosVendidos = 0;
	public synchronized void  cuadroPintado(int cuadrosPintados) {
		this.cuadrosPintados = cuadrosPintados;
	
			
			while(procesoPintor == false && turno == 0) {
				
				try {
					wait();
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
				
				
			}
			while(turno == 1) {
				try {
					wait();
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
			}
			this.cuadrosPintados++;
			System.out.println("Se ha pintado un cuadro por el pintor, son cuadros pintados: " + this.cuadrosPintados);
			turno = 1;
			
				procesoPintor = false;
				procesoCliente = true;
				
			
			notifyAll();
		
	}
	
	public synchronized void cuadroVendido(int cuadrosVendidos) {
		this.cuadrosVendidos = cuadrosVendidos;
		
			while(procesoCliente==false) {
				
			
				try {
					wait();
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}

			
			
			cuadrosPintados = cuadrosPintados - cuadrosVendidos;
			System.out.println("Se ha vendido un cuadro");
				procesoCliente=false;
				procesoPintor=true;
			
			notifyAll();
			contadorCuadrosVendidos++;
			System.out.println("Se han vendido estos cuadros: " + contadorCuadrosVendidos);
		
	}

	@Override
	public synchronized void cuadroPintadoAyudante(int cuadrosPintadosAyudante) {
		// TODO Auto-generated method stub
		while(procesoPintor == false) {
			
			try {
				wait();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		}
		
		while(turno == 0) {
			try {
				wait();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		}
		this.cuadrosPintados++;
		System.out.println("Se ha pintado un cuadro por el ayudante, son cuadros pintados: " + this.cuadrosPintados);
		turno = 0;
		
			procesoPintor = false;
			procesoCliente = true;
			
		
		notifyAll();
		
	}

}
