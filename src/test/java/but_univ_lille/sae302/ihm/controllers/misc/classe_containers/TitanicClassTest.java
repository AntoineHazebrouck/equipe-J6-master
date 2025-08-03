package but_univ_lille.sae302.ihm.controllers.misc.classe_containers;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.File;

import org.junit.jupiter.api.Test;

import but_univ_lille.sae302.model.computing.Column;
import but_univ_lille.sae302.model.datas.classes.Titanic;
import but_univ_lille.sae302.model.datas.contained_classes.TitanicContainer;

public class TitanicClassTest {
	@Test
	void path_to_csv()
	{
		assertEquals(new File("./res/csv/titanic.csv"), new TitanicContainer().getClassFile());
	}

	@Test
	void iris_class()
	{
		assertEquals(Titanic.class, new TitanicContainer().getActualClass());
	}

	@Test
	void colums_can_be_accessed()
	{
		assertFalse(new TitanicContainer().getProperties().isEmpty());
		assertTrue(new TitanicContainer().getProperties().contains(new Column("Parch", false)));
	}

	@Test
	void is_null()
	{
		assertFalse(new TitanicContainer().isNull());
	}
}
