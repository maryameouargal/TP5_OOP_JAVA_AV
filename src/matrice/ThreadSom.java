package matrice;

public class ThreadSom extends Thread {

	private final int[] ligne;
	private final int index;
	private int som = 0;

	// On passe l'index et le nom pour faciliter les logs
	public ThreadSom(int[] ligne, int index) {
		this.ligne = ligne;
		this.index = index;
		this.setName("T-Ligne-" + index);
	}

	@Override
	public void run() {
		System.out.println("[START] " + getName() + " -> traite la ligne " + index);

		for (int val : ligne) {
			som += val;
			try {
				// Petite pause pour rendre le parallélisme visible dans la console
				Thread.sleep(50);
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				return;
			}
		}

		System.out.println("[END] " + getName() + " -> ligne " + index + " somme = " + som);
	}

	// Getter pour récupérer la somme depuis le thread principal
	public int getSom() {
		return som;
	}
}