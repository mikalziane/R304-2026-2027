package commerce;

public class Commande  {
	private double montant; 	// en euros
	private int poids; 			// en grammes
	private static double tauxLivraison = 0.2;
	
	public Commande(double montant, int poids) {		
		assert montant > 0. && poids > 0;
		this.montant = montant;
		this.poids = poids;		
	}
	
	public double getCoutLivraison () {
		return this.montant * Commande.tauxLivraison;
	}

	public double getMontant() {
		return montant;
	}

	public int getPoids() {
		return poids;
	}
}
