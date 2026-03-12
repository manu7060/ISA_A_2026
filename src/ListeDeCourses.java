import java.util.Scanner;

public class ListeDeCourses {

	public static void main(String[] args) {

		Scanner lireClavier = new Scanner(System.in);
		float total = 0;
		float article;
		int nombreArticle;

		System.out.print("Entrez le nombre d'articles supérieur à 0 :");
		nombreArticle = lireClavier.nextInt();

		while (nombreArticle < 0) {
			System.out.println("Le nombre d'article doit être supérieur à 0");
			System.out.print("Entrez le nombre d'articles supérieur à 0 :");
			nombreArticle = lireClavier.nextInt();
		} // fin while

		do {
			System.out.print("Entrez le montant de l'article :");
			article = lireClavier.nextFloat();
			while (article < 0) {
				System.out.println("Le montant doit être supérieur à 0");
				System.out.print("Entrez le montant de l'article :");
				article = lireClavier.nextFloat();
			} // fin while
			total += article;
			nombreArticle--;
		} while (nombreArticle > 0);// fin do
		System.out.println("Le total est de : " + total);
		System.out.println("Terminé");

	}// fin main
}// fin programme