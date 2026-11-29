package vente;

import contacts.Client;
import contacts.Fournisseur;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class VenteTest {
	@Test
	void test() {
		IContact jean = new Client ("Jean","CB 12345");
		IContact dupont = new Fournisseur("Ets Dupont", "Cpte 98765");
		Vente vente = new Vente();

		vente.ajouter(jean);
		assertEquals("Debiter CB 12345 de 300.0€", vente.debiter("Jean", 300));
		
		vente.ajouter(dupont);
		assertEquals("Virer 5000.0€ sur Cpte 98765", vente.payer("Ets Dupont", 5000));
		
		// on ne doit pas payer un inconnu
		assertThrows(IllegalArgumentException.class,
	            ()->{
	            	vente.payer("Inconnu", 5000);
	            });
		
		// on ne doit pas payer un client
		assertThrows(IllegalArgumentException.class,
	            ()->{
	            	vente.payer("Jean",5000);
	            });
		
		// on ne doit pas debiter un inconnu
		assertThrows(IllegalArgumentException.class,
	            ()->{
	            	vente.debiter("Inconnu",300);
	            });

		// on ne doit pas débiter un fournisseur
		assertThrows(IllegalArgumentException.class,
	            ()->{
	            	vente.debiter("Ets Dupont",300);
	            });
	}
}
