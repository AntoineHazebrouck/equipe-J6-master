package but_univ_lille.sae302.model.computing;

import java.util.Map;

public class DistanceManhattan implements Distance {
	public double distance(Classifiable elm1, Classifiable elm2, Map<Column, Extremum> extremums, Normalizer n) {
		double result = 0.0;
		for (Data data : elm1.getDatas()) {
			if (data.getColumn().getQualitative()) {
				result += (data.getValue().equals(elm2.getValue(data.getColumn())) ? 0 : 1);
			} else {
				// On peut caster en double car si ce n'est pas drastique, alors c'est un double
				result += Math.abs(
						n.normalise((Double) data.getValue(), extremums.get(data.getColumn()))
						-
						n.normalise((Double) elm2.getValue(data.getColumn()), extremums.get(data.getColumn()))
					);
			}
		}
		return result;
	}

	public String toString() {
		return "Manhattan";
	}
}
