package parc;

public class Parc {
	private Voiture v;
	private VoitureHybride vh;
	public Parc(Voiture v, VoitureHybride vh) {
		this.v = v;
		this.vh = vh;
	}
	public double getAutonomieTotale() {
		double a1 = v.getReservoir() / v.getConsommation() * 100;
		double a2 = vh.getReservoir() / (vh.getConsommation() * (1.0 - vh.reduction())) * 100;
		return a1 + a2;
	}
}
