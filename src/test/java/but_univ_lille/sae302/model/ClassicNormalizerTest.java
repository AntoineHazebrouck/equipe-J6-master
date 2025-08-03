package but_univ_lille.sae302.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import but_univ_lille.sae302.model.computing.ClassicNormalizer;
import but_univ_lille.sae302.model.computing.Extremum;


class ClassicNormalizerTest {

	@Test
	void test_normalisation() {
		ClassicNormalizer norm = new ClassicNormalizer();
		Extremum ext = new Extremum(10.0, 110.0);
		assertEquals(0.5, norm.normalise(60.0, ext));
		assertEquals(0.2, norm.normalise(30.0, ext));
		assertEquals(0.75, norm.normalise(85.0, ext));
	}

}
