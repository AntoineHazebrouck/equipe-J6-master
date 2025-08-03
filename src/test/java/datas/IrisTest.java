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
import but_univ_lille.sae302.model.computing.Data;
import but_univ_lille.sae302.model.datas.classes.Iris;

class IrisTest {
	Iris i;
	List<Column> columns;
	
	@BeforeEach
	void init() throws Exception {
		HeaderColumnNameMappingStrategy<Iris> ms = new HeaderColumnNameMappingStrategy<>();
		ms.setType(Iris.class);

		Reader reader = Files.newBufferedReader(new File("./res/csv_for_tests/iris.csv").toPath());
		CsvToBean<Iris> cb = new CsvToBeanBuilder<Iris>(reader).withType(Iris.class).withMappingStrategy(ms).build();
		i = cb.parse().get(0);
		
		columns = new ArrayList<>();
		columns.add(new Column("sepal.length"));
		columns.add(new Column("sepal.width"));
		columns.add(new Column("petal.length"));
		columns.add(new Column("petal.width"));
	}

	@Test
	void test_get_datas() {
		List<Data> response = new ArrayList<>();
		response.add(new Data(columns.get(0), 10.0));
		response.add(new Data(columns.get(1), 20.0));
		response.add(new Data(columns.get(2), 5.0));
		response.add(new Data(columns.get(3), 15.0));
		
		assertEquals(response.toString(), i.getDatas().toString());
	}
	
	@Test
	void test_init_and_get_columns() {
		Iris.init();
		assertEquals(columns.toString(), Iris.columns.toString());
		assertEquals(columns.toString(), i.getColumns().toString());
	}
	
	@Test
	void test_get_to_classify() {
		assertEquals("Versicolor", i.getToClassify());
	}
	
	@Test
	void test_get_value() {
		assertEquals(10.0, i.getValue(columns.get(0)));
		assertEquals(20.0, i.getValue(columns.get(1)));
		assertEquals(5.0, i.getValue(columns.get(2)));
		assertEquals(15.0, i.getValue(columns.get(3)));
		assertEquals(null, i.getValue(new Column("Colonne autre")));
	}
	
	@Test
	void test_to_string() {
		assertEquals("[sepal.length=10.0;sepal.width=20.0;petal.length=5.0;petal.width=15.0;variety=Versicolor]", i.toString());
	}

}
