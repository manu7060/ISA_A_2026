import java.util.Scanner;

public class NombreDeVoyelles {

	public static void main(String[] args) {
		Scanner lireClavier = new Scanner(System.in);
		String phrase;
		String voyelle = "aeiou";
		do {
			int nombreDeVoyelle = 0;
			System.out.print("Entrez une phrase : ");
			phrase = lireClavier.nextLine().toLowerCase();
			for (int i = 0; i < phrase.length(); ++i) {
				for (int j = 0; j < voyelle.length(); ++j) {
					if (phrase.charAt(i) == voyelle.charAt(j)) {
						nombreDeVoyelle++;
					} // fin if
				} // fin for
			} // fin for
			if (!phrase.equalsIgnoreCase("zero")) {
				// utilisation des couleurs dans l'affichage
				System.out.println("Le nombre de voyelle est de : \u001B[32m" + nombreDeVoyelle + "\u001B[0m");
			} else {
				System.out.println("\u001B[31mAu revoir");
			}
		} while (!phrase.equalsIgnoreCase("zero"));

	}// fin main
}// fin programme