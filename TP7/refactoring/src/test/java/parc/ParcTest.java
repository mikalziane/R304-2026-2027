package parc;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;


class ParcTest {

	@Test
	void test() {
		Voiture v = new Voiture(50, 10.);
		VoitureHybride vh = new VoitureHybride(32, 10., 0.2);
		Parc parc = new Parc(v, vh);
		assertEquals(900, parc.getAutonomieTotale());
	}

}
