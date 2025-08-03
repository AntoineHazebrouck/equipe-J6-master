package but_univ_lille.sae302.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.File;
import java.io.Reader;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.opencsv.bean.CsvToBean;
import com.opencsv.bean.CsvToBeanBuilder;
import com.opencsv.bean.HeaderColumnNameMappingStrategy;

import but_univ_lille.sae302.model.computing.ClassicNormalizer;
import but_univ_lille.sae302.model.computing.Classifiable;
import but_univ_lille.sae302.model.computing.Classifier;
import but_univ_lille.sae302.model.computing.DistanceEuclidienne;
import but_univ_lille.sae302.model.computing.Normalizer;
import but_univ_lille.sae302.model.datas.classes.Pokemon;
import but_univ_lille.sae302.model.datas.classes.Titanic;

class DistanceEuclidienneTest {
	List<Pokemon> pokemons = null;
	List<Titanic> titanics = null;
	
	@BeforeEach
	void init() throws Exception {
		if (pokemons == null) {
			HeaderColumnNameMappingStrategy<Pokemon> ms = new HeaderColumnNameMappingStrategy<>();
			ms.setType(Pokemon.class);
	
			Reader reader = Files.newBufferedReader(new File("./res/csv_for_tests/pokemon.csv").toPath());
			CsvToBean<Pokemon> cb = new CsvToBeanBuilder<Pokemon>(reader).withType(Pokemon.class).withMappingStrategy(ms).build();
			pokemons = cb.parse();
		}
		if (titanics == null) {
			HeaderColumnNameMappingStrategy<Titanic> ms = new HeaderColumnNameMappingStrategy<>();
			ms.setType(Titanic.class);
	
			Reader reader = Files.newBufferedReader(new File("./res/csv_for_tests/titanic.csv").toPath());
			CsvToBean<Titanic> cb = new CsvToBeanBuilder<Titanic>(reader).withType(Titanic.class).withMappingStrategy(ms).build();
			titanics = cb.parse();
		}
	}

	@Test
	void test_distance_between_two_pokemons() {
		List<Classifiable> list = new ArrayList<>();
		list.add(pokemons.get(0));
		list.add(pokemons.get(1));
		list.add(pokemons.get(2));
		Classifier c = new Classifier(list);
		Normalizer norm = new ClassicNormalizer();
		
		assertEquals(4.0, new DistanceEuclidienne().distance(pokemons.get(0), pokemons.get(1), c.getExtremums(), norm));
		assertEquals(1.5, new DistanceEuclidienne().distance(pokemons.get(0), pokemons.get(2), c.getExtremums(), norm));
		assertEquals(2.5, new DistanceEuclidienne().distance(pokemons.get(1), pokemons.get(2), c.getExtremums(), norm));
	}
	
	@Test
	void test_distance_with_qualitative_columns() {
		List<Classifiable> list = new ArrayList<>();
		list.add(titanics.get(0));
		list.add(titanics.get(1));
		list.add(titanics.get(2));
		Classifier c = new Classifier(list);
		Normalizer norm = new ClassicNormalizer();
		
		assertEquals(6.0, new DistanceEuclidienne().distance(titanics.get(0), titanics.get(1), c.getExtremums(), norm));
		assertEquals(3.5, new DistanceEuclidienne().distance(titanics.get(0), titanics.get(2), c.getExtremums(), norm));
		assertEquals(4.5, new DistanceEuclidienne().distance(titanics.get(1), titanics.get(2), c.getExtremums(), norm));
	}
	
	@Test
	void test_to_string() {
		assertEquals("Euclidienne", new DistanceEuclidienne().toString());
	}

}
