package but_univ_lille.sae302.model.computing;

import java.util.List;

public interface Classifiable {
	public List<Data> getDatas();
	public Object getToClassify();
	public Object getValue(Column prop); // return the value of a data
	public List<Column> getColumns();
	public void setToClassify(Object toClassify);
}
