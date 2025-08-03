package but_univ_lille.sae302.ihm.controllers.misc;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import but_univ_lille.sae302.model.computing.Classifiable;
import but_univ_lille.sae302.model.computing.Column;
import but_univ_lille.sae302.model.datas.contained_classes.ClassContainer;

public class CurrentProperties {
    protected Column firstProperty;
    protected Column secondProperty;
    protected ClassContainer actualClass;
    protected Set<Classifiable> selectedPoints;
    protected int nbNeighborsForStrenght;
    protected double percentageToTest;

    public CurrentProperties(String firstProperty, String secondProperty,
            ClassContainer actualClass) {
        this.firstProperty = getPropertyByName(firstProperty, actualClass.getProperties());
        this.secondProperty = getPropertyByName(secondProperty, actualClass.getProperties());
        this.actualClass = actualClass;
        this.selectedPoints = new HashSet<>();
    }

    public CurrentProperties() {
        this.selectedPoints = new HashSet<>();
    }

    public Set<Classifiable> getSelectedPoints() {
        return selectedPoints;
    }

    public void setSelectedPoints(Set<Classifiable> selectedPoints) {
        this.selectedPoints = selectedPoints;
    }

    public CurrentProperties(Column firstProperty, Column secondProperty) {
        this.firstProperty = firstProperty;
        this.secondProperty = secondProperty;
    }


    public Column getPropertyByName(String name, List<Column> properties) {
        for (Column property : properties) {
            if (property.getName().equals(name)) {
                return property;
            }
        }
        throw new IllegalStateException("The given property is not in the list");
    }

    public Column getFirstProperty() {
        return firstProperty;
    }

    public Column getSecondProperty() {
        return secondProperty;
    }

    public ClassContainer getActualClass() {
        return actualClass;
    }

    public void setActualClass(ClassContainer aClass) {
        this.actualClass = aClass;
    }

    public void setFirstProperty(Column firstProperty) {
        this.firstProperty = firstProperty;
    }

    public void setSecondProperty(Column secondProperty) {
        this.secondProperty = secondProperty;
    }

    public int getNbNeighborsForStrenght() {
        return nbNeighborsForStrenght;
    }

    public void setNbNeighborsForStrenght(int nbNeighborsForStrenght) {
        this.nbNeighborsForStrenght = nbNeighborsForStrenght;
    }


    public double getPercentageToTest() {
        return percentageToTest;
    }

    public void setPercentageToTest(double percentageToTest) {
        this.percentageToTest = percentageToTest;
    }

}
