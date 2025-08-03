package datas;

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

import but_univ_lille.sae302.model.computing.Column;
import but_univ_lille.sae302.model.datas.classes.Pokemon;

class PokemonTest {
	List<Pokemon> pokemons;
	ArrayList<Column> columns;
	
	@BeforeEach
	void init() throws Exception {
		HeaderColumnNameMappingStrategy<Pokemon> ms = new HeaderColumnNameMappingStrategy<>();
		ms.setType(Pokemon.class);

		Reader reader = Files.newBufferedReader(new File("./res/csv_for_tests/pokemon.csv").toPath());
		CsvToBean<Pokemon> cb = new CsvToBeanBuilder<Pokemon>(reader).withType(Pokemon.class).withMappingStrategy(ms).build();
		pokemons = cb.parse();
		
		columns = new ArrayList<>();
		columns.add(new Column("base_egg_steps"));
		columns.add(new Column("capture_rate"));
		columns.add(new Column("experience_growth"));
		columns.add(new Column("speed"));
	}

	@Test
	void test_get_columns() {		
		assertEquals(columns.toString(), pokemons.get(0).getColumns().toString());
	}
	
	@Test
	void test_get_to_classify() {		
		assertEquals(false, pokemons.get(0).getToClassify());
	}
	
	@Test
	void test_get_value() {		
		assertEquals(10.0, pokemons.get(0).getValue(columns.get(0)));
		assertEquals(null, pokemons.get(0).getValue(new Column("Colonne invalide")));
	}
	
	@Test
	void test_to_string() {
		assertEquals("[base_egg_steps=10.0;capture_rate=100.0;experience_growth=1000.0;speed=10000.0;legendary=false]", pokemons.get(0).toString());
	}

}
