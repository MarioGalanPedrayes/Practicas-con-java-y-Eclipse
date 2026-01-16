package Monitor;

public class Abogado extends Thread{
	String nombre;
	int informes;
	Buffer ubicacion;
	public Abogado(String nombre, int informes, Buffer ubicacion) {
		this.nombre = nombre;
		this.informes = informes;
		this.ubicacion = ubicacion;
	}
	public void run() {
		while(true){
			try {
				Thread.sleep(300);
				System.out.println("La " + nombre + " ha procesado informes");
				ubicacion.procesarInformes();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		
		}
	}
}
