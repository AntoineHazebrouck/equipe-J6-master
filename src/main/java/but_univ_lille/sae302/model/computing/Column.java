package but_univ_lille.sae302.model.computing;

import java.util.Objects;

public class Column {
	// Une colonne est définie mais ne contient pas de valeur
	private String name;
	boolean qualitative;
	
	public Column(String name, boolean qualitative) {
		this.name = name;
		this.qualitative = qualitative;
	}
	
	public Column(String name) {
		this(name, false);
	}
	
	public String getName() {
		return this.name;
	}
	
	public boolean getQualitative() {
		return this.qualitative;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public void setQualitative(boolean qualitative) {
		this.qualitative = qualitative;
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(name, qualitative);
	}

	@Override
	public boolean equals(Object obj) {
		// self check
        if (this == obj)
            return true;
        // null check
        if (obj == null)
            return false;
        // type check and cast
        if (getClass() != obj.getClass())
            return false;
        Column col = (Column) obj;
        // field comparison
		return this.toString().equals(col.toString());
	}

	@Override
	public String toString() {
		return name;
	}

	public String toString2() {
		return "[name="+this.name+";qualitative="+this.qualitative+"]";
	}
}
