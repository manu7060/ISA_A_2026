import java.util.Scanner;

public class BoucleTQ1 {

	public static void main(String[] args) {
		Scanner lireClavier = new Scanner(System.in);

		int cote;
		int surface;

		System.out.print("Enter la valeur du cote ou 0 pour sortie : ");
		cote = lireClavier.nextInt();

		while (cote > 0) {
			surface = cote * cote;
			System.out.println("La surface est : " + surface);
			System.out.print("Enter la valeur du cote ou 0 pour sortie : ");
			cote = lireClavier.nextInt();
		} // fin while
		System.out.println("Terminé");

	}// fin main

}// fin programme