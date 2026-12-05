package consommation;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;


class VoitureTest {
	@Test
	void test() {
		IVehicule v = new Voiture(30., 10.);
		assertEquals(30., v.getReservoir());
		assertEquals(10., v.getConsommation());
	}
}
