package but_univ_lille.sae302.model.datas.contained_classes;

import java.util.List;

import but_univ_lille.sae302.model.computing.Column;
import but_univ_lille.sae302.model.datas.classes.Null;

public class NullContainer extends ClassContainer {

	public NullContainer() {
		super(Null.class, null);
	}

	@Override
	public String toString() {
		return "Choisissez une classe";
	}

	@Override
	public String name() {
		return "Null";
	}

	@Override
	public List<Column> getProperties() {
		return null;
	}

	@Override
	public boolean isNull() {
		return true;
	}
	
}
