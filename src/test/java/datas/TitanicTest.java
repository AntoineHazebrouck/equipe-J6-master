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
import but_univ_lille.sae302.model.datas.classes.Titanic;

class TitanicTest {
	List<Titanic> titanics;
	ArrayList<Column> columns;
	
	@BeforeEach
	void init() throws Exception {
		HeaderColumnNameMappingStrategy<Titanic> ms = new HeaderColumnNameMappingStrategy<>();
		ms.setType(Titanic.class);

		Reader reader = Files.newBufferedReader(new File("./res/csv_for_tests/titanic.csv").toPath());
		CsvToBean<Titanic> cb = new CsvToBeanBuilder<Titanic>(reader).withType(Titanic.class).withMappingStrategy(ms).build();
		titanics = cb.parse();
		
		columns = new ArrayList<>();
		columns.add(new Column("Pclass"));
		columns.add(new Column("Sex", true));
		columns.add(new Column("Age"));
		columns.add(new Column("SibSp"));
		columns.add(new Column("Parch"));
		columns.add(new Column("Fare"));
		columns.add(new Column("Embarked", true));
	}

	@Test
	void test_get_columns() {		
		assertEquals(columns.toString(), titanics.get(0).getColumns().toString());
	}
	
	@Test
	void test_get_to_classify() {		
		assertEquals(0, titanics.get(0).getToClassify());
	}
	
	@Test
	void test_get_value() {		
		assertEquals(10.0, titanics.get(0).getValue(columns.get(0)));
		assertEquals(null, titanics.get(0).getValue(new Column("Colonne invalide")));
	}

}
