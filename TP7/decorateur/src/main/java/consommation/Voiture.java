package consommation;

public class Voiture implements IVehicule {
	private double reservoir; 	// en litres de carburant
	private double consommation;	// en litres pour 100 km
	public Voiture(double reservoir, double consommation) {
		this.reservoir = reservoir;
		this.consommation = consommation;
	}
	@Override
	public double getConsommation() { return consommation; }
	@Override
	public double getReservoir() { return reservoir; }
}
