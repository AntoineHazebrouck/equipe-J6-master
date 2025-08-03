package but_univ_lille.sae302.ihm.controllers.misc.classe_containers;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.File;

import org.junit.jupiter.api.Test;

import but_univ_lille.sae302.model.computing.Column;
import but_univ_lille.sae302.model.datas.classes.Pokemon;
import but_univ_lille.sae302.model.datas.contained_classes.PokemonContainer;

public class PokemonClassTest {
	@Test
	void path_to_csv()
	{
		assertEquals(new File("./res/csv/pokemon_train.csv"), new PokemonContainer().getClassFile());
	}

	@Test
	void iris_class()
	{
		assertEquals(Pokemon.class, new PokemonContainer().getActualClass());
	}

	@Test
	void colums_can_be_accessed()
	{
		assertFalse(new PokemonContainer().getProperties().isEmpty());
		assertTrue(new PokemonContainer().getProperties().contains(new Column("capture_rate", false)));
	}

	@Test
	void is_null()
	{
		assertFalse(new PokemonContainer().isNull());
	}
}
