package contacts;

import vente.IContact;

public class Client implements IContact {
	private String nom;
	private String carte;
	public Client(String nom, String carte) {
		this.nom = nom;
		this.carte = carte;
	}
	@Override
	public String getNom() {
		return nom;
	}
	@Override
	public String getCarte() {
		return carte;
	}
	@Override
	public String getCompte() {
		return null;
	}
}
