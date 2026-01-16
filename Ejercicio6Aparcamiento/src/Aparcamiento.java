//metodos de la seccion critica
public interface Aparcamiento {
	public int CochesAparcaos();
	public int capacidad();
	public void entrar(String nombre);
	public void salir(String nombre);
	int CochesTotales();
}
