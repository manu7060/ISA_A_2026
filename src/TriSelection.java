
public class TriSelection {

	public static void main(String[] args) {

		int tab[] = new int[10];
		int indiceMin, tmp;

		// initialisation du tableau
		for (int i = 0; i < tab.length; ++i) {
			tab[i] = (int) (Math.random() * 100);
		} // fin for

		// affichage du tableau non trié
		for (int i = 0; i < tab.length; ++i) {
			System.out.print(tab[i] + " ");
		} // fin for
		System.out.println();

		// Trier le tableau
		for (int i = 0; i < tab.length; ++i) {
			indiceMin = i;
			for (int j = i + 1; j < tab.length; ++j) {
				if (tab[j] < tab[indiceMin]) {
					indiceMin = j;
				} // fin if
			} // fin for
				// permutation
			tmp = tab[i];
			tab[i] = tab[indiceMin];
			tab[indiceMin] = tmp;
		} // fin for

		// affichage du tableau trié
		for (int i = 0; i < tab.length; ++i) {
			System.out.print(tab[i] + " ");
		} // fin for
		System.out.println();

	}

}
