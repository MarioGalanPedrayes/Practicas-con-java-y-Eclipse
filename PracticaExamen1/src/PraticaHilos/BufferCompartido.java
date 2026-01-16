package PraticaHilos;

public class BufferCompartido implements Buffer{
	
	int area;
	int sumatorioAreas = 0;	
	
	
	public void sumar(int area) {
		this.area = area;
		sumatorioAreas += area;
	}
	
	public int getSumatorioAreas() {
		return sumatorioAreas;
	}
	public void setSumatorioAreas(int sumatorioAreas) {
		this.sumatorioAreas = sumatorioAreas;
	}
}
