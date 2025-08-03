package but_univ_lille.sae302.model.datas.contained_classes;

import java.io.File;
import java.util.List;

import but_univ_lille.sae302.model.computing.Column;
import but_univ_lille.sae302.model.datas.classes.Titanic;

public class TitanicContainer extends ClassContainer {
    public TitanicContainer() {
        super(Titanic.class, new File("./res/csv/titanic.csv"));
    }

    @Override
    public String toString() {
        return "Titanic";
    }

    @Override
    public String name() {
        return "Titanic";
    }

    @Override
    public List<Column> getProperties() {
        Titanic.init();
        return Titanic.columns;
    }

    @Override
    public boolean isNull() {
        // TODO Auto-generated method stub
        return false;
    }

    
}
