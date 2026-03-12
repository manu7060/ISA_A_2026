import java.util.Scanner;

public class BoucleFaire1 {

	public static void main(String[] args) {
		Scanner lireClavier = new Scanner(System.in);

		int cote;
		int surface;

		do {
			System.out.print("Enter la valeur du cote ou 0 pour sortie : ");
			cote = lireClavier.nextInt();

			if (cote > 0) {
				surface = cote * cote;
				System.out.println("La surface est : " + surface);
			} // fin if

		} while (cote > 0);// fin faire-tant que

		System.out.println("Terminé");

	}// fin main

}// fin programme
