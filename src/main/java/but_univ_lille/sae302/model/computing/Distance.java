package but_univ_lille.sae302.model.computing;

import java.util.Map;

public interface Distance {
	public double distance(Classifiable elm1, Classifiable elm2, Map<Column, Extremum> extremums, Normalizer n);
}
