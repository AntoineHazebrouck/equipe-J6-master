package but_univ_lille.sae302.model.computing;

import java.util.Objects;

public class Data {
	// Une data est l'assemblage d'une colonne et de sa valeur
	Column column;
	Object value;
	
	public Data(Column column, Object value) {
		this.column = column;
		this.value = value;
	}

	public Column getColumn() {
		return column;
	}

	public Object getValue() {
		return value;
	}

	public void setColumn(Column column) {
		this.column = column;
	}

	public void setValue(Object value) {
		this.value = value;
	}
	
	public String toString() {
		return "[column="+column+";value="+value+"]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(column, value);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Data other = (Data) obj;
		return Objects.equals(column, other.column) && Objects.equals(value, other.value);
	}
}
