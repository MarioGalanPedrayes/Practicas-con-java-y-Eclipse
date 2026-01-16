package AparcamientoPropio;

public interface aparcamiento_buffer {
	public int capacidad_actual();
	public void entra(String nombre);
	public void salir(String nombre);
}
