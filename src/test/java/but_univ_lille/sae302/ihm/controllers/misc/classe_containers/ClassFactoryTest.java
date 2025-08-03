package but_univ_lille.sae302.ihm.controllers.misc.classe_containers;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import but_univ_lille.sae302.model.computing.ClassicNormalizer;
import but_univ_lille.sae302.model.computing.Classifiable;
import but_univ_lille.sae302.model.computing.Classifier;
import but_univ_lille.sae302.model.datas.classes.Iris;
import but_univ_lille.sae302.model.datas.classes.Pokemon;
import but_univ_lille.sae302.model.datas.classes.Titanic;
import but_univ_lille.sae302.model.datas.contained_classes.ClassContainer;
import but_univ_lille.sae302.model.datas.contained_classes.IrisContainer;
import but_univ_lille.sae302.model.datas.contained_classes.NullContainer;
import but_univ_lille.sae302.model.datas.contained_classes.PokemonContainer;
import but_univ_lille.sae302.model.datas.contained_classes.TitanicContainer;

class ClassFactoryTest {
	Classifiable classifiable;
	Classifier classifier;

	@BeforeEach
	void setUp() {
		classifier = new Classifier();
	}

	@Test
	void creating_from_null_class() {
		classifier.setCurrentClass(new NullContainer());
		classifiable = ClassContainer.create("Null", classifier, new ClassicNormalizer(), 5, false);
		assertNull(classifiable.getDatas());
		assertNull(classifiable.getColumns());
	}

	@Test
	void creating_from_iris_class() {
		classifier.setCurrentClass(new IrisContainer());
		classifiable = ClassContainer.create("Iris 3.0 3.0 3.0 3.0 Setosa", classifier, new ClassicNormalizer(), 5, false);
		assertEquals(new Iris(3.0, 3.0, 3.0, 3.0, "Setosa").toString(), classifiable.toString());
	}

	@Test
	void creating_from_pokemon_class() {
		classifier.setCurrentClass(new PokemonContainer());
		classifiable = ClassContainer.create("Pokemon 3.0 3.0 3.0 3.0 False", classifier, new ClassicNormalizer(), 5, false);
		assertEquals(new Pokemon(3.0, 3.0, 3.0, 3.0, false).toString(), classifiable.toString());
	}

	@Test
	void creating_from_titanic_class() {
		classifier.setCurrentClass(new TitanicContainer());
		classifiable = ClassContainer.create("Titanic 3.0 male 18.0 3.0 3.0 3.0 S hello 1", classifier, new ClassicNormalizer(), 5, false);
		assertEquals(new Titanic(3.0, "male", 18.0, 3.0, 3.0, 3.0, 'S', "hello", 1).toString(),
				classifiable.toString());
	}
}
