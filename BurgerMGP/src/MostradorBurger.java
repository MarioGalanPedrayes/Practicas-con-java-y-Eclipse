
public class MostradorBurger implements Mostrador 
{
	private int perritosTotales=0;
	private int perritosPreparados=1;//al inicio haya un perrito listo
	
	public MostradorBurger(int perritosTotales)
	{
		this.perritosTotales=perritosTotales;
	}
	@Override
	//lo invoca el cliente 
	public void cogerPerrito() 
	{
		
		perritosTotales++;
	}
    //lo invoca el cocinero
	@Override
	public void prepararPerrito() 
	{
		perritosPreparados++;
	}
	//getter para terminar los bucles de los hilos
	//devuelve los perritos cogidos y no los preparados
	public int TotalPerritos()
	{
		return perritosTotales;
	}
}
