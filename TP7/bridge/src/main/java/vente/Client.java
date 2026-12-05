package vente;

public class Client {
	private int numero;
	private boolean fidele;

	public Client (int numero, boolean fidele) {
		this.numero = numero;
		this.fidele = fidele;
	}

	public boolean fidele() { return fidele; }
	public int numero() { return numero; }
}
