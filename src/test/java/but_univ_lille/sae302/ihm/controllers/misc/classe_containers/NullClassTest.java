package but_univ_lille.sae302.ihm.controllers.misc.classe_containers;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import but_univ_lille.sae302.model.datas.contained_classes.ClassContainer;
import but_univ_lille.sae302.model.datas.contained_classes.NullContainer;

public class NullClassTest {
	ClassContainer nullContainer;

	@BeforeEach
	void setUp()
	{
		nullContainer = new NullContainer();
	}

	@Test
	void null_container_is_null()
	{
		assertTrue(nullContainer.isNull());
	}

	@Test
	void string()
	{
		assertEquals("Choisissez une classe", nullContainer.toString());
	}

	@Test
	void name()
	{
		assertEquals("Null", nullContainer.name());
	}

	@Test
	void file_is_null()
	{
		assertNull(nullContainer.getClassFile());
	}
}
