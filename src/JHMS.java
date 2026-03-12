import java.util.Scanner;

public class JHMS {

	public static void main(String[] args) {
		Scanner lireClavier = new Scanner(System.in);

		int nombreSeconde;
		int jour, heure, minute, seconde;

		System.out.print("Entrez le nombre de secondes : ");
		nombreSeconde = lireClavier.nextInt();
		if (nombreSeconde > 0) {
			jour = nombreSeconde / 86400;
			nombreSeconde = nombreSeconde - (jour * 86400);
			heure = nombreSeconde / 3600;
			nombreSeconde = nombreSeconde - (heure * 3600);
			minute = nombreSeconde / 60;
			seconde = nombreSeconde - (minute * 60);

			System.out
					.println(jour + " jours, " + heure + " heures, " + minute + " minutes, " + seconde + " secondes.");
		} else {
			System.out.println("Le nombre de secondes doit être plus grand que zéro");
		}
		System.out.println("Terminé");

	}// fin main
}// fin programme