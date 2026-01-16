package Semaforos;

public class MostradorCompartido implements Mostrador{

	int totalPerritos;
	int cliente;
	@Override
	public void cogerPerrito() {
		
		
	}

	@Override
	public void prepararPerrito() {
		
		
	}

	@Override
	public int totalPerritos() {
		// TODO Auto-generated method stub
		return 0;
	}
	
	public void mensaje(String mensaje) { //Método creeado para no tener que poner System.out.println tantas veces
		System.out.println(mensaje);
	}

}
