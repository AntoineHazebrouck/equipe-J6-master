package but_univ_lille.sae302.model.datas.contained_classes;

import java.io.File;
import java.util.List;

import but_univ_lille.sae302.model.computing.Column;
import but_univ_lille.sae302.model.datas.classes.Pokemon;

public class PokemonContainer extends ClassContainer {
    
	public PokemonContainer(String filename) {
        super(Pokemon.class, new File(filename));
    }
	
	public PokemonContainer() {
        this("./res/csv/pokemon_train.csv");
    }

    @Override
    public String toString() {
        return "Pokemon";
    }

    @Override
    public String name() {
        return "Pokemon";
    }

    @Override
    public List<Column> getProperties() {
        Pokemon.init();
        return Pokemon.columns;
    }

    @Override
    public boolean isNull() {
        // TODO Auto-generated method stub
        return false;
    }

    
}
