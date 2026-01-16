
public class Parking implements Aparcamiento {

	private int CAPACIDAD = 0;
	private int cochesAparcaos = 0;
	private int cochesTotales = 0;
	//constructor para inicializar capacidad y coches iniciales
	public Parking(int capacidad, int cochesInicio){
		CAPACIDAD = capacidad;
		cochesAparcaos = cochesInicio;
	}
	
	@Override
	//getter para obtener los coches que hay en el aparcamiento 
	public int CochesAparcaos() {
		return cochesAparcaos;
	}

	@Override
	//getter para obtener la capacidad total del aparcamieto
	public int capacidad() {
		return CAPACIDAD;
	}
	
	@Override
	//getter para 
	public int CochesTotales() {
		return cochesTotales;
	}

	@Override
	//metodo llamado por un coche cuando llega
	public void entrar(String nombre) {
		cochesAparcaos++;
		System.out.println(nombre + " entró! Hay dentro "+ cochesAparcaos);
		
	}

	@Override
	//metodo invocado por un coche cuando sale
	public void salir(String nombre) {
		cochesAparcaos--;
		cochesTotales++;
		System.out.println(nombre + " salió! Hay dentro "+ cochesAparcaos);
		
		
	}
}
