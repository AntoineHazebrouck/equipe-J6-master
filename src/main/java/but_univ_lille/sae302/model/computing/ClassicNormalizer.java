package but_univ_lille.sae302.model.computing;

public class ClassicNormalizer implements Normalizer {
	public Double normalise(Double value, Extremum ext) {
		return (value-ext.getMin())/(ext.getMax()-ext.getMin());
	}
}
