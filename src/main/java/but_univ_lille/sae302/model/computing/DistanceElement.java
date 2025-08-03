package but_univ_lille.sae302.model.computing;

import java.util.Objects;

public class DistanceElement implements Comparable<DistanceElement> {
	private Classifiable element;
	private Double distance;
	
	public DistanceElement(Classifiable element, Double distance) {
		this.element = element;
		this.distance = distance;
	}

	public Classifiable getElement() {
		return element;
	}

	public Double getDistance() {
		return distance;
	}

	public void setElement(Classifiable element) {
		this.element = element;
	}

	public void setDistance(Double distance) {
		this.distance = distance;
	}

	public int compareTo(DistanceElement o) {
		if ((this.getDistance()-o.getDistance()) > 0.0) {
			return 1;
		} else if ((this.getDistance()-o.getDistance()) < 0.0) {
			return -1;
		} else {
			return 0;
		}
	}

	@Override
	public int hashCode() {
		return Objects.hash(distance, element);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		DistanceElement other = (DistanceElement) obj;
		return Objects.equals(distance, other.distance) && Objects.equals(element, other.element);
	}
}
