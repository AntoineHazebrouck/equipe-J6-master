package but_univ_lille.sae302.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import but_univ_lille.sae302.model.computing.ClassicNormalizer;
import but_univ_lille.sae302.model.computing.Classifiable;
import but_univ_lille.sae302.model.computing.Classifier;
import but_univ_lille.sae302.model.computing.Column;
import but_univ_lille.sae302.model.computing.DistanceEuclidienne;
import but_univ_lille.sae302.model.computing.ParseCSV;
import but_univ_lille.sae302.model.computing.Point;
import but_univ_lille.sae302.model.datas.classes.Iris;
import but_univ_lille.sae302.model.datas.classes.Pokemon;
import but_univ_lille.sae302.model.datas.contained_classes.ClassContainer;
import but_univ_lille.sae302.model.datas.contained_classes.IrisContainer;
import but_univ_lille.sae302.model.datas.contained_classes.NullContainer;
import but_univ_lille.sae302.model.datas.contained_classes.PokemonContainer;
import but_univ_lille.sae302.model.datas.contained_classes.TitanicContainer;

class ClassifierTest {
	List<Classifiable> pokemons;
	Classifier classifier;
	Column col1;
	Column col2;
	final static Double DELTA = Math.pow(10, -5);
	
	@BeforeEach
	void init() throws IOException {
		pokemons = ParseCSV.load(new File("./res/csv_for_tests/pokemon.csv"), Pokemon.class);
	}
	
	@Test
	void test_get_datas() throws IOException {
		Classifier c = new Classifier();
		c.setCurrentClass(new PokemonContainer("./res/csv_for_tests/pokemon.csv"));
		assertEquals(pokemons.toString(), c.getDatas().toString());
	}
	
	@Test
	void test_add_une_valeur() throws IOException {
		Classifier c = new Classifier();
		c.setCurrentClass(new PokemonContainer());
		assertTrue(c.add(c.getDatas().get(0)));
		assertEquals(c.getDatas().get(0), c.getDatas().get(c.getDatas().size()-1));
	}
	
	@Test
	void test_strength() throws IOException {
		Classifier c = new Classifier();
		c.setCurrentClass(new PokemonContainer());
		assertEquals(0.99, c.getTotalStrength(3, 0.2, new ClassicNormalizer(), new DistanceEuclidienne()), 0.001);
		assertEquals(0.924, c.getTotalStrength(c.getDatas().size(), 0.2, new ClassicNormalizer(), new DistanceEuclidienne()), 0.001);
		assertEquals(0, c.getTotalStrength(3, 0.0, new ClassicNormalizer(), new DistanceEuclidienne()));
	}
	
	@Test
	void test_get_datas_for_chart() throws IOException {
		Classifier c = new Classifier();
		c.setCurrentClass(new PokemonContainer("./res/csv_for_tests/pokemon.csv"));
		ArrayList<Point> goodAnswer = new ArrayList<>();
		goodAnswer.add(new Point(10.0, 100.0, pokemons.get(0)));
		goodAnswer.add(new Point(50.0, 500.0, pokemons.get(1)));
		goodAnswer.add(new Point(25.0, 250.0, pokemons.get(2)));
		assertEquals(goodAnswer.get(0).toString(), c.getDatasForChart(Pokemon.columns.get(0), Pokemon.columns.get(1)).get(0).toString());
		assertEquals(goodAnswer.get(1).toString(), c.getDatasForChart(Pokemon.columns.get(0), Pokemon.columns.get(1)).get(1).toString());
		assertEquals(goodAnswer.get(2).toString(), c.getDatasForChart(Pokemon.columns.get(0), Pokemon.columns.get(1)).get(2).toString());
		assertEquals(goodAnswer.toString(), c.getDatasForChart(Pokemon.columns.get(0), Pokemon.columns.get(1)).toString());
	}
	
	@BeforeEach
	void init2() {
		classifier = new Classifier();
	}

	@Test
	void loading_iris()
	{
		classifier.setCurrentClass(new IrisContainer());

		assertFalse(classifier.getDatas().isEmpty());

		col1 = new IrisContainer().getProperties().get(0);
		col2 = new IrisContainer().getProperties().get(1);
		assertFalse(classifier.getDatasForChart(col1, col2).isEmpty());
	}

	@Test
	void loading_titanic()
	{
		classifier.setCurrentClass(new TitanicContainer());

		assertFalse(classifier.getDatas().isEmpty());

		col1 = new TitanicContainer().getProperties().get(0);
		col2 = new TitanicContainer().getProperties().get(1);
		assertFalse(classifier.getDatasForChart(col1, col2).isEmpty());
	}

	@Test
	void loading_pokemon()
	{
		classifier.setCurrentClass(new PokemonContainer());

		assertFalse(classifier.getDatas().isEmpty());

		col1 = new PokemonContainer().getProperties().get(0);
		col2 = new PokemonContainer().getProperties().get(1);
		assertFalse(classifier.getDatasForChart(col1, col2).isEmpty());
	}

	@Test
	void null_class_is_empty()
	{
		assertEquals(new NullContainer(), classifier.getCurrentClass());
		assertNull(classifier.getDatas()); //TODO peut etre juste vider et remplir la liste au lieu de la reinstancier & check null
	}

	@Test
	void changing_class()
	{
		classifier.setCurrentClass(new PokemonContainer());
		assertEquals(new PokemonContainer(), classifier.getCurrentClass());
		assertFalse(classifier.getDatas().isEmpty());

		col1 = new PokemonContainer().getProperties().get(0);
		col2 = new PokemonContainer().getProperties().get(1);
		assertFalse(classifier.getDatasForChart(col1, col2).isEmpty());

		assertEquals(Pokemon.class, classifier.getDatas().get(0).getClass());
		
		classifier.setCurrentClass(new IrisContainer());
		assertEquals(new IrisContainer(), classifier.getCurrentClass());
		assertFalse(classifier.getDatas().isEmpty());
		
		col1 = new IrisContainer().getProperties().get(0);
		col2 = new IrisContainer().getProperties().get(1);
		assertFalse(classifier.getDatasForChart(col1, col2).isEmpty());
		
		assertEquals(Iris.class, classifier.getDatas().get(0).getClass());

	}

	@Test
	void adding_iris()
	{
		classifier.setCurrentClass(new IrisContainer());
		col1 = new IrisContainer().getProperties().get(0);
		col2 = new IrisContainer().getProperties().get(1);

		assertFalse(classifier.getDatas().isEmpty());
		assertFalse(classifier.getDatasForChart(col1, col2).isEmpty());
		assertEquals(150, classifier.getDatas().size());
		assertEquals(150, classifier.getDatasForChart(col1, col2).size());
		

		classifier.add(new Iris(3, 3, 3, 3, "Setosa"));

		assertEquals(151, classifier.getDatas().size());
		assertEquals(151, classifier.getDatasForChart(col1, col2).size());
	}

	@Test
	void changing_class_resets_lists()
	{
		classifier.setCurrentClass(new IrisContainer());

		assertEquals(150, classifier.getDatas().size());
		

		classifier.add(new Iris(3, 3, 3, 3, "Setosa"));

		assertEquals(151, classifier.getDatas().size());

		classifier.setCurrentClass(new TitanicContainer());

		assertEquals(891, classifier.getDatas().size());

		classifier.setCurrentClass(new IrisContainer());

		assertEquals(150, classifier.getDatas().size());
	}

	@Test
	void changing_to_same_classinstance_doesnt_reinstanciate_anything()
	{
		ClassContainer iris = new IrisContainer();
		classifier.setCurrentClass(iris);

		classifier.add(new Iris(3, 3, 3, 3, "Setosa"));

		assertEquals(151, classifier.getDatas().size());
		
		classifier.setCurrentClass(iris);
		
		assertEquals(151, classifier.getDatas().size());
	}

	@Test
	void changing_to_same_class_doesnt_reinstanciate_anything()
	{
		classifier.setCurrentClass(new IrisContainer());

		classifier.add(new Iris(3, 3, 3, 3, "Setosa"));

		assertEquals(151, classifier.getDatas().size());
		
		classifier.setCurrentClass(new IrisContainer());
		
		assertEquals(151, classifier.getDatas().size());
	}
}
