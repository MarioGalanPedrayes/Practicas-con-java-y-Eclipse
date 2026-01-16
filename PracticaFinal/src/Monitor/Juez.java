package Monitor;

public class Juez extends Thread{
	String nombre;
	int informes;
	Buffer ubicacion;
	public Juez(String nombre, int informes, Buffer ubicacion) {
		this.nombre = nombre;
		this.informes = informes;
		this.ubicacion = ubicacion;
	}
	
	public void run() {
		while(true) {
			try {
				Thread.sleep(600);
				System.out.println("La " + nombre + " ha recibido informes");
				ubicacion.recibirInformes();
				
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
	}
}
