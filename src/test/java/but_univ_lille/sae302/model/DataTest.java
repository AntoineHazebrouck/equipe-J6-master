package but_univ_lille.sae302.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

import but_univ_lille.sae302.model.computing.Column;
import but_univ_lille.sae302.model.computing.Data;

class DataTest {

	@Test
	void test_get_and_set_column() {
		Column col1 = new Column("Colonne1");
		Column col2 = new Column("Colonne2");
		Data data = new Data(col1, 30.0);
		assertEquals(col1, data.getColumn());		
		data.setColumn(col2);
		assertEquals(col2, data.getColumn());
	}
	
	@Test
	void test_get_and_set_value() {
		Column col = new Column("Colonne");
		Data data = new Data(col, 30.0);
		assertEquals(30.0, data.getValue());
		data.setValue(40.0);
		assertEquals(40.0, data.getValue());
	}
	
	@Test
	void test_equals_and_hashcode() {
		Column col = new Column("Colonne");
		Data d1 = new Data(col, 20.0);
		Data d2 = new Data(col, 25.0);
		
		assertEquals(false, d1.equals(d2)); // Sonarlint n'aime pas assertTrue
		d2.setValue(20.0);
		assertEquals(true, d1.equals(d2)); // Sonarlint n'aime pas assertTrue
		assertEquals(true, d1.equals(d1)); // Sonarlint n'aime pas assertTrue
		assertEquals(false, d1.equals(null)); // Sonarlint n'aime pas assertTrue
		assertEquals(false, d2.equals(0.0));
	}

}
