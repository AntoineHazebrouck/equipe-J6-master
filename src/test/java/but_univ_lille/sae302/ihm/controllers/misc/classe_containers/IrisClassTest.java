package but_univ_lille.sae302.ihm.controllers.misc.classe_containers;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.File;

import org.junit.jupiter.api.Test;

import but_univ_lille.sae302.model.computing.Column;
import but_univ_lille.sae302.model.datas.classes.Iris;
import but_univ_lille.sae302.model.datas.contained_classes.IrisContainer;

class IrisClassTest {
	@Test
	void path_to_csv()
	{
		assertEquals(new File("./res/csv/iris.csv"), new IrisContainer().getClassFile());
	}

	@Test
	void iris_class()
	{
		assertEquals(Iris.class, new IrisContainer().getActualClass());
	}

	@Test
	void colums_can_be_accessed()
	{
		assertFalse(new IrisContainer().getProperties().isEmpty());
		assertTrue(new IrisContainer().getProperties().contains(new Column("sepal.length", false)));
	}

	@Test
	void is_null()
	{
		assertFalse(new IrisContainer().isNull());
	}
}
