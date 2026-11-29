package contacts;

import vente.IContact;

public class Fournisseur implements IContact {
	private String nom;
	private String compte;
	public Fournisseur(String nom, String compte) {
		this.nom = nom;
		this.compte = compte;
	}
	@Override
	public String getNom() {
		return nom;
	}
	@Override
	public String getCarte() {
		return null;
	}
	@Override
	public String getCompte() {
		return compte;
	}
}
