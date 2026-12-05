package vente;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class CommandeTest {
	private static final Client CLIENT_FIDELE = new Client (1, true);
	private static final Client CLIENT_PAS_FIDELE = new Client (2, false);
	
	@Test
	void test() {
		Commande c = new Commande(99.99, CLIENT_FIDELE);
		double mf = c.getMontantFinal();
		assertEquals(89.99, mf, 0.01);
		
		c = new Commande(99.99, CLIENT_PAS_FIDELE);
		assertEquals(99.99, c.getMontantFinal(), 0.01);

		c = new Commande(100, CLIENT_PAS_FIDELE);
		assertEquals(90., c.getMontantFinal(), 0.01);

		c = new Commande(100, CLIENT_FIDELE);
		assertEquals(90., c.getMontantFinal(), 0.01);
	}
}


