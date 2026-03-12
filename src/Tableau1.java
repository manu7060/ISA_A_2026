
public class Tableau1 {

	public static void main(String[] args) {
		// Déclaration des variables
		int tab[] = new int[100];
		int indiceLePlusGrand = 0;
		int indiceLePlusPetit = 0;
		int somme = 0;
		float moyenne;

		// initialisation du tableau
		for (int i = 0; i < tab.length; ++i) {
			tab[i] = (int) (Math.random() * 100);
		} // fin for

		// affichage du tableau
		for (int i = 0; i < tab.length; ++i) {
			System.out.print(tab[i] + " ");
		} // fin for
		System.out.println();

		// recherche du plus grand
		for (int i = 0; i < tab.length; ++i) {
			if (tab[i] > tab[indiceLePlusGrand]) {
				indiceLePlusGrand = i;
			} // fin if
		} // fin for
		System.out.println("Le plus grand est : " + tab[indiceLePlusGrand] + " à l'indice " + indiceLePlusGrand);

		// recherche du plus petit
		for (int i = 0; i < tab.length; ++i) {
			if (tab[i] < tab[indiceLePlusPetit]) {
				indiceLePlusPetit = i;
			} // fin if
		} // fin for
		System.out.println("Le plus petit est : " + tab[indiceLePlusPetit] + " à l'indice " + indiceLePlusPetit);

		// Calculer la somme des éléments du tableau
		for (int i = 0; i < tab.length; ++i) {
			somme = somme + tab[i];
		} // fin for
		System.out.println("La somme des éléments du tableau est : " + somme);

		// Calculer la moyenne des éléments du tableau
		moyenne = (float) somme / tab.length;
		System.out.println("La moyenne est : " + moyenne);

		System.out.println("Terminé");
	}// fin main

}// fin programme