import java.util.Scanner;

public class NombreDeE {

	public static void main(String[] args) {

		Scanner lireClavier = new Scanner(System.in);
		String phrase;
		int nombreDeLettreE = 0;

		System.out.print("Entrez une phrase : ");
		phrase = lireClavier.nextLine();

		System.out.println("La longueur de la phrase : " + phrase.length() + " caractères.");

		for (int i = 0; i < phrase.length(); i++) {
			System.out.print(i + " ");
			if (phrase.charAt(i) == 'e') {
				nombreDeLettreE++;
			} // fin if
		} // fin for

		System.out.println("\nLe nombre de lettre e : " + nombreDeLettreE);

		lireClavier.close();
	}// fin main
}// fin programme