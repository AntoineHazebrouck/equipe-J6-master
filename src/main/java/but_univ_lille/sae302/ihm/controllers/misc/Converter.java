package but_univ_lille.sae302.ihm.controllers.misc;

import java.util.List;

import but_univ_lille.sae302.model.computing.Classifiable;
import but_univ_lille.sae302.model.computing.Classifier;
import but_univ_lille.sae302.model.computing.Point;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.chart.XYChart.Data;
import javafx.scene.chart.XYChart.Series;

public class Converter {
    private Classifier model;

    public Converter(Classifier model) {
        this.model = model;
    }



    public ObservableList<Series<Number, Number>> getSeries(CurrentProperties couple) {
        
        CategoryManager seriesManager = new CategoryManager();
        ObservableList<Series<Number, Number>> series = FXCollections.observableArrayList();

        List<Classifiable> elements = model.getDatas();

        for (Object category : seriesManager.categoriesMaxTen(elements)) {
            ObservableList<Data<Number, Number>> displayedData =
                    FXCollections.observableArrayList();


            for (Point point : model.getDatasForChart(couple.getFirstProperty(),
                    couple.getSecondProperty())) {
                if (((Classifiable) point.getSubject()).getToClassify().equals(category)) {
                    displayedData.add(new Data<>(
                            (Double) point.getX(),
                            (Double) point.getY(),
                            point.getSubject()
                            ));
                }
            }
            Series<Number, Number> currentSeries = new Series<>();
            currentSeries.setName(category.toString());
            currentSeries.setData(displayedData);

            series.add(currentSeries);
        }
        return series;
    }

    
}
