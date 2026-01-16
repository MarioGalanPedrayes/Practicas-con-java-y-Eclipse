package MGP;

import java.io.Serializable;

public class opcionesEIdentificacion implements Serializable{
	
	boolean identificado;
	String opcion;
	public opcionesEIdentificacion() {
		
	}
	
	public boolean getIdentificado() {
		return identificado;
	}
	public void setIdentificado(boolean identificado) {
		this.identificado = identificado;
	}
	public String getOpcion() {
		return opcion;
	}
	public void setOpcion(String opcion) {
		this.opcion = opcion;
	}

}
