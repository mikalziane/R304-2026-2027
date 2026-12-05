package parc;

public class Voiture {
	protected int reservoir; 		// en litres
	protected double consommation;	// en litres aux 100 km

	public Voiture(int reservoir, double consommation) {
		this.reservoir = reservoir;
		this.consommation = consommation;
	}

	public int getReservoir() {
		return reservoir;
	}
	
	public double getConsommation() {
		return consommation;
	}

}
