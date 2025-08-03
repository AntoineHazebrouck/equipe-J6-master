package but_univ_lille.sae302.model.datas.contained_classes;

import java.io.File;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

import but_univ_lille.sae302.model.computing.Classifiable;
import but_univ_lille.sae302.model.computing.Classifier;
import but_univ_lille.sae302.model.computing.Column;
import but_univ_lille.sae302.model.computing.DistanceEuclidienne;
import but_univ_lille.sae302.model.computing.Normalizer;
import but_univ_lille.sae302.model.datas.classes.Iris;
import but_univ_lille.sae302.model.datas.classes.Null;
import but_univ_lille.sae302.model.datas.classes.Pokemon;
import but_univ_lille.sae302.model.datas.classes.Titanic;

public abstract class ClassContainer {
    private Class<? extends Classifiable> actualClass;
    private File csvFile;

    ClassContainer(Class<? extends Classifiable> actualClass, File csvFile) {
        this.actualClass = actualClass;
        this.csvFile = csvFile;
    }

    public Class<? extends Classifiable> getActualClass() {
        return actualClass;
    }

    public File getClassFile() {
        return csvFile;
    }

    @Override
    public abstract String toString();

    public abstract String name();

    public abstract List<Column> getProperties();

    public abstract boolean isNull();

    public static Set<ClassContainer> getAllClasses() {
        Set<ClassContainer> classes = new HashSet<>();
        classes.add(new IrisContainer());
        classes.add(new PokemonContainer());
        classes.add(new TitanicContainer());
        return classes;
    }

    // e.g.: Iris 3 3 3 3 Setosa
    public static Classifiable create(String instructions, Classifier model, Normalizer norm,
            int nbNeighborsToAdd, boolean needstoBeClassified) {
        if (instructions == null || instructions.isBlank())
            throw new IllegalStateException("Incorrect");
        List<String> parsedInstructions = List.of(instructions.split(" "));
        String first = parsedInstructions.get(0);
        // si null
        if (first.equals("Null")) {
            return new Null();
        }
        Classifiable value = new Null();
        // si iris
        if (first.equals("Iris")) {
            value = new Iris(Double.parseDouble(parsedInstructions.get(1)),
                    Double.parseDouble(parsedInstructions.get(2)),
                    Double.parseDouble(parsedInstructions.get(3)),
                    Double.parseDouble(parsedInstructions.get(4)),
                    parsedInstructions.get(5)
                    // "Unknown"
            );
        }
        // si pokemon
        if (first.equals("Pokemon")) {
            value = new Pokemon(Double.parseDouble(parsedInstructions.get(1)),
                    Double.parseDouble(parsedInstructions.get(2)),
                    Double.parseDouble(parsedInstructions.get(3)),
                    Double.parseDouble(parsedInstructions.get(4)),
                    Boolean.parseBoolean(parsedInstructions.get(5))
                    // false
                    );
        }
        // si titanic
        if (first.equals("Titanic")) {
            value = new Titanic(Double.parseDouble(parsedInstructions.get(1)),
                    parsedInstructions.get(2), Double.parseDouble(parsedInstructions.get(3)),
                    Double.parseDouble(parsedInstructions.get(4)),
                    Double.parseDouble(parsedInstructions.get(5)),
                    Double.parseDouble(parsedInstructions.get(6)),
                    parsedInstructions.get(7).charAt(0), 
                    parsedInstructions.get(8),
                    Integer.parseInt(parsedInstructions.get(9))
                    // 0
                    );
        }
        if (needstoBeClassified)
            value.setToClassify(
                    model.classify(value, nbNeighborsToAdd, norm, new DistanceEuclidienne()));

        return value;
    }

    @Override
	public int hashCode() {
		return Objects.hash(actualClass, csvFile);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ClassContainer other = (ClassContainer) obj;
		return Objects.equals(actualClass, other.actualClass) && Objects.equals(csvFile, other.csvFile);
	}
}
