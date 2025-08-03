package but_univ_lille.sae302.ihm.controllers.misc.event_handlers;

import java.util.Set;

import but_univ_lille.sae302.ihm.controllers.misc.CurrentProperties;
import but_univ_lille.sae302.model.computing.Classifiable;
import but_univ_lille.sae302.model.computing.Data;
import javafx.event.EventHandler;
import javafx.scene.chart.XYChart;
import javafx.scene.control.TreeItem;
import javafx.scene.control.TreeView;
import javafx.scene.input.MouseEvent;

public class PointClickedEventHandler implements EventHandler<MouseEvent> {
    private Set<XYChart.Data<Number, Number>> selectedPoints;
    private CurrentProperties currentProperties;
    private XYChart.Data<Number, Number> source;
    private TreeView<String> displayedSelection;

    public PointClickedEventHandler(Set<XYChart.Data<Number, Number>> selectedPoints,
            CurrentProperties currentProperties, XYChart.Data<Number, Number> source,
            TreeView<String> displayedSelection) {
        this.selectedPoints = selectedPoints;
        this.currentProperties = currentProperties;
        this.source = source;
        this.displayedSelection = displayedSelection;
    }

    @Override
    public void handle(MouseEvent event) {
        if (!event.isShiftDown()) {
            for (XYChart.Data<Number, Number> data : selectedPoints) {
                data.getNode().setStyle("");
            }
            // selectedData.getItems().clear();
            currentProperties.getSelectedPoints().clear();
        }
        source.getNode().setStyle("-fx-background-color: blue");
        // selectedData.getItems().add((Classifiable) data.getExtraValue());
        currentProperties.getSelectedPoints().add((Classifiable) source.getExtraValue());

        // TODO ajouter supprimer
        displayedSelection.getRoot().getChildren().clear();

        int count = 0;
        for (Classifiable data : currentProperties.getSelectedPoints()) {
            count ++;
            TreeItem<String> toAdd = new TreeItem<>(currentProperties.getActualClass().name() + count);
            toAdd.setExpanded(true);
            for (Data column : data.getDatas()) {
                toAdd.getChildren().add(new TreeItem<String>(
                    column.getColumn().toString() + " : " +
                    column.getValue().toString()));
            }
            displayedSelection.getRoot().getChildren().add(toAdd);
        }
    }

}
