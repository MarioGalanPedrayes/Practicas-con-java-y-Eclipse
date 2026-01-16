package Hilos;

import java.util.Scanner;

public class Gestor{
	
	public static void main(String[]args) {
		
		int cajerasDisponibles = 10;
		
		for(int i = 0; i < cajerasDisponibles; i++) {
			(new Cajera("CajeraNº" + i, (int) (Math.random()*10))).start();;
		}
	}

}
