package but_univ_lille.sae302.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import java.io.File;
import java.io.Reader;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.opencsv.bean.CsvToBean;
import com.opencsv.bean.CsvToBeanBuilder;
import com.opencsv.bean.HeaderColumnNameMappingStrategy;

import but_univ_lille.sae302.model.computing.DistanceElement;
import but_univ_lille.sae302.model.datas.classes.Pokemon;

class DistanceElementTest {
	DistanceElement d;
	List<Pokemon> pokemons = null;
	
	@BeforeEach
	void init() throws Exception {
		if (pokemons == null) {
			HeaderColumnNameMappingStrategy<Pokemon> ms = new HeaderColumnNameMappingStrategy<>();
			ms.setType(Pokemon.class);
	
			Reader reader = Files.newBufferedReader(new File("./res/csv_for_tests/pokemon.csv").toPath());
			CsvToBean<Pokemon> cb = new CsvToBeanBuilder<Pokemon>(reader).withType(Pokemon.class).withMappingStrategy(ms).build();
			pokemons = cb.parse();
		}
		d = new DistanceElement(pokemons.get(0), 5.0);
	}
	
	@Test
	void test_get_and_set_element() {
		assertEquals(pokemons.get(0), d.getElement());
		d.setElement(pokemons.get(1));
		assertEquals(pokemons.get(1), d.getElement());
	}
	
	@Test
	void test_get_and_set_value() {
		assertEquals(5.0, d.getDistance());
		d.setDistance(2.5);
		assertEquals(2.5, d.getDistance());
	}
	
	@Test
	void test_compare_to() {
		DistanceElement d2 = new DistanceElement(pokemons.get(0), 5.2);
		assertEquals(-1, d.compareTo(d2));
		d2.setDistance(2.5);
		assertEquals(1, d.compareTo(d2));
		assertEquals(-1, d2.compareTo(d));
		d2.setDistance(5.0);
		assertEquals(0, d2.compareTo(d));
		assertEquals(0, d.compareTo(d2));
	}
	
	@Test
	void test_sort() {
		DistanceElement d2 = new DistanceElement(pokemons.get(0), 5.2);
		DistanceElement d3 = new DistanceElement(pokemons.get(0), 2.3);
		ArrayList<DistanceElement> response = new ArrayList<>();
		response.add(d3); // Plus petit
		response.add(d); // Entre deux
		response.add(d2); // Plus grand
		
		ArrayList<DistanceElement> from = new ArrayList<>();
		from.add(d2); // Plus grand
		from.add(d3); // Plus petit
		from.add(d); // Entre deux
		
		assertNotEquals(response, from);
		Collections.sort(from);
		assertEquals(response, from);
	}
	
	@Test
	void test_equals_and_hashcode() {
		DistanceElement d2 = new DistanceElement(pokemons.get(0), 5.2);
		DistanceElement d3 = new DistanceElement(pokemons.get(0), 2.3);
		assertEquals(true, d2.equals(d2));
		assertEquals(false, d2.equals(null));
		assertEquals(false, d2.equals(d3));
		assertEquals(false, d2.equals(0.0));
	}

}
