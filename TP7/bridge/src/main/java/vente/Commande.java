package vente;

public class Commande {
	private static final double MONTANT_MINIMUM = 100.;
	private static final int POURCENTAGE_REDUCTION = 10;
	
	private double montant;
	private Client client;

	public Commande(double montant, Client client) {	
		this.montant = montant;
		this.client = client;
	}
	
	public double getMontant() {
		return montant;
	}
	
	public double getMontantFinal() {
		int pourcentage = 100; 
		if (client.fidele() || montant >= MONTANT_MINIMUM)
			pourcentage -= POURCENTAGE_REDUCTION;
		return montant *(pourcentage / 100.); // surtout pas 100 entier
	}
}

