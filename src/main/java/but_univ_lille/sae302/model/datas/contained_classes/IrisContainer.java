package but_univ_lille.sae302.model.datas.contained_classes;

import java.io.File;
import java.util.List;

import but_univ_lille.sae302.model.computing.Column;
import but_univ_lille.sae302.model.datas.classes.Iris;

public class IrisContainer extends ClassContainer {
    public IrisContainer() {
        super(Iris.class, new File("./res/csv/iris.csv"));
    }

    @Override
    public String toString() {
        return "Iris";
    }

    @Override
    public String name() {
        return "Iris";
    }

    @Override
    public List<Column> getProperties() {
        Iris.init();
        return Iris.columns;
    }

    @Override
    public boolean isNull() {
        return false;
    }
    
}
