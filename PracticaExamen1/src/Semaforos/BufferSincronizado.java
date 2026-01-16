package Semaforos;

public class BufferSincronizado implements Buffer{
int elemento;

public void darValor(int elemento) {
	
		this.elemento = elemento;
		
	}
	
	public void ConsumirElemento(int consumoElemento) {
		elemento -= consumoElemento;
		System.err.println("Se ha consumido "+consumoElemento+" elementos");
	}
	
public void ProducirElemento(int producidoElemento) {
	elemento += producidoElemento;
	System.err.println("Se ha producido " +producidoElemento + "  elementos");
	}
}
