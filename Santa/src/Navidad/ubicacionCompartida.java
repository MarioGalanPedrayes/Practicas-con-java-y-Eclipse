package Navidad;

public class ubicacionCompartida {
	boolean esFinal=false;
	int renosTotales = 0;
	int elfosTotales = 0;
	boolean hayReno = false;
	public boolean getEsFinal() {
		return esFinal;
	}
	public void setEsFinal() {
		esFinal=true;
	}
	public boolean getHayReno() {
		return hayReno;
	}
	public void setHayReno() {
		hayReno=true;
	}
	public void setNoHayReno() {
		hayReno=false;
	}
	public void setSumRenosTotales() {
		renosTotales++;
	}
	public int getSumRenosTotales() {
		return renosTotales;
	}
	public void setSumElfosTotales() {
		elfosTotales++;
	}
	public int getSumElfosTotales() {
		return elfosTotales;
	}
}
