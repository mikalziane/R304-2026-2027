package population;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;


class VilleTest {
	@Test
	void test() {
		Ville v = new Ville("Paris", 2000000);
		assertEquals("Paris", v.getNom());
		assertEquals(2000000, v.getPop());
	}
}
