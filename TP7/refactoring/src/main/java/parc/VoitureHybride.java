package parc;

public class VoitureHybride extends Voiture {
	private double reduction;
	public VoitureHybride(int reservoir, double consommation, double reduction) {
		super(reservoir, consommation);
		this.reduction = reduction;
	}
	public double reduction() { return reduction;}
}
