package but_univ_lille.sae302.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import but_univ_lille.sae302.model.computing.Column;

class ColumnTest {
	Column col;
	Column colQuali;
	
	@BeforeEach
	void init() {
		col = new Column("Colonne");
		colQuali = new Column("Colonne Qualitative", true);
	}

	@Test
	void test_get_and_set_name() {
		assertEquals("Colonne", col.getName());
		assertEquals("Colonne Qualitative", colQuali.getName());
		
		col.setName("Colonne 1");

		assertEquals("Colonne 1", col.getName());
		assertEquals("Colonne Qualitative", colQuali.getName());
		
		colQuali.setName("Colonne 2");		

		assertEquals("Colonne 1", col.getName());
		assertEquals("Colonne 2", colQuali.getName());
	}
	
	@Test
	void test_get_and_set_qualitative() {
		assertEquals(false, col.getQualitative()); // Sonarlint n'aime pas assertTrue
		assertEquals(true, colQuali.getQualitative()); // Sonarlint n'aime pas assertTrue

		col.setQualitative(true);
		
		assertEquals(true, col.getQualitative()); // Sonarlint n'aime pas assertTrue
		assertEquals(true, colQuali.getQualitative()); // Sonarlint n'aime pas assertTrue

		colQuali.setQualitative(false);
		
		assertEquals(true, col.getQualitative()); // Sonarlint n'aime pas assertTrue
		assertEquals(false, colQuali.getQualitative()); // Sonarlint n'aime pas assertTrue
	}
	
	@Test
	void test_equals() {
		assertEquals(false, col.equals(colQuali));
		colQuali.setName("Colonne");
		colQuali.setQualitative(false);
		assertEquals(true, col.equals(colQuali));
		assertEquals(true, col.equals(col));
		assertEquals(false, col.equals(null));
		assertEquals(false, col.equals(0.0));
	}
	
	@Test
	void test_to_string() {
		assertEquals("Colonne", col.toString());
		assertEquals("Colonne Qualitative", colQuali.toString());
		
		col.setQualitative(true);
		col.setName("Colonne 1");
		
		assertEquals("Colonne 1", col.toString());
	}
}
