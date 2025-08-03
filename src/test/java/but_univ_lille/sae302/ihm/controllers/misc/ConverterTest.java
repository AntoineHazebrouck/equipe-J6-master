package but_univ_lille.sae302.ihm.controllers.misc;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import but_univ_lille.sae302.model.computing.Classifier;
import but_univ_lille.sae302.model.datas.contained_classes.IrisContainer;
import javafx.collections.ObservableList;
import javafx.scene.chart.XYChart.Series;

class ConverterTest {
    Classifier model;
    Converter converter;
    CurrentProperties usedCouple;

    @BeforeEach
    void setUp()
    {
        model = new Classifier();
        model.setCurrentClass(new IrisContainer());

        converter = new Converter(model);
        usedCouple = new CurrentProperties("petal.length", "petal.width", new IrisContainer());
    }

    @Test
    void converter_returns_right_amount_of_categories()
    {

        ObservableList<Series<Number, Number>> series = converter.getSeries(usedCouple);
        assertEquals(3, series.size());
    }

    @Test
    void returned_categories_contain_right_amount_of_points()
    {
        ObservableList<Series<Number, Number>> series = converter.getSeries(usedCouple);
        assertEquals(50, series.get(0).getData().size());
        assertEquals(50, series.get(1).getData().size());
        assertEquals(50, series.get(2).getData().size());
    }

    @Test
    void series_are_named_accordingly()
    {
        ObservableList<Series<Number, Number>> series = converter.getSeries(usedCouple);
        assertEquals("Virginica", series.get(0).getName());
        assertEquals("Versicolor", series.get(1).getName());
        assertEquals("Setosa", series.get(2).getName());
    }
    
    // @Test
    // void converter_returns_usable_series_containing_three_series()
    // {
        

    // }
}
