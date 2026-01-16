package PracticaFinal;

public class Gestor {

	public static void main (String[]args) {
		String[] registroTestigos = new String[3];
		String[] registroTestigos2 = new String[5];

		registroTestigos[0]="Luis";
		registroTestigos[1]="Rosa";
		registroTestigos[2]="Marta";
		
		registroTestigos2[0]="Luisa";
		registroTestigos2[1]="Jose";
		registroTestigos2[2]="Marcos";
		registroTestigos2[3]="Aron";
		registroTestigos2[4]="María";
		Thread tre = new Thread(new Runa("Juan Francisco", registroTestigos));
		Thread tr = new Thread(new Runa("Jose Manuel", registroTestigos2));
		
		tre.start();
		tr.start();
	}
}
