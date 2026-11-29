package commerce;

import java.util.HashMap;
import java.util.Map;


public class CommandeInternationale extends Commande {
	private static double tva = 0.1;
	private static Map<String, Double> fraisLivraison = new HashMap<String, Double> ();
	
	private double montantHT;
	private String paysLivraison;
	
	static {
		fraisLivraison.put("Allemagne",10D);
		fraisLivraison.put("Angleterre", 8D);
		fraisLivraison.put("Espagne",6D);
	}

	public CommandeInternationale(int numero, double montantHT, String paysLivraison) {
		super(numero);
		assert fraisLivraison.containsKey(paysLivraison);
		this.montantHT = montantHT;
		this.paysLivraison = paysLivraison;
	}

	@Override
	public double getMontantTTC() {	
		return montantHT * (1 + tva) + fraisLivraison.get(paysLivraison);
	}

	@Override
	public double getMontantHT() {
		return montantHT;
	}

	public Object getPaysLivraison() {
		return paysLivraison;
	}
}
