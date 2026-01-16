package UDP18;

import java.net.DatagramPacket;

public class FormateoDatos {
	String cadena;
	public FormateoDatos() {
		
	}
	
	public String formateado(DatagramPacket datos) {
		cadena = new String(datos.getData(), 0, datos.getLength() );		
		return cadena;
	}

}
