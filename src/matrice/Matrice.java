package matrice;

public class Matrice {

	static void affiche(int[][] t) {
		for (int[] ligne : t) {
			for (int val : ligne) {
				System.out.print(val + "\t");
			}
			System.out.println();
		}
	}

	public static void main(String[] args) throws InterruptedException {
		// 1) Taille de la matrice (10 par défaut)
		int n = (args.length > 0) ? Integer.parseInt(args[0]) : 10;

		int[][] m = new int[n][n];
		int[] som = new int[n];
		ThreadSom[] threads = new ThreadSom[n];

		// 2) Remplissage aléatoire de la matrice
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				m[i][j] = (int) (Math.random() * 10);
			}
		}

		// 3) Affichage
		System.out.println(" Matrice générée ");
		affiche(m);

		// 4) Création et démarrage des threads
		for (int i = 0; i < n; i++) {
			threads[i] = new ThreadSom(m[i], i);
			threads[i].start();
		}

		// 5) Attente de la fin de tous les threads
		for (int i = 0; i < n; i++) {
			threads[i].join();
		}

		// 6) Récupération des résultats
		int total = 0;
		System.out.println("\n Résultats par ligne ");
		for (int i = 0; i < n; i++) {
			som[i] = threads[i].getSom();
			System.out.println("Ligne " + i + " -> " + som[i]);
			total += som[i];
		}

		// 7) Affichage final
		System.out.println("\nSomme = " + total);
	}
}