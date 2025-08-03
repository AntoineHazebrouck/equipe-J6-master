package but_univ_lille.sae302.ihm.controllers.misc.event_handlers;

import java.beans.PropertyChangeListener;

import but_univ_lille.sae302.ihm.controllers.misc.CurrentProperties;
import but_univ_lille.sae302.model.computing.Column;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.ChoiceBox;

public class XYChoiceBoxEventHandler implements EventHandler<ActionEvent> {
    private CurrentProperties currentProperties;
    private ChoiceBox<Column> propertySelector;
    private PropertyChangeListener controller;
    private boolean first;

    public XYChoiceBoxEventHandler(PropertyChangeListener controller, ChoiceBox<Column> propertySelector,
            CurrentProperties currentProperties, Boolean first) {
        this.propertySelector = propertySelector;
        this.controller = controller;
        this.currentProperties = currentProperties;
        this.first = first;
    }

    @Override
    public void handle(ActionEvent event) {
        if (first) {
            currentProperties.setFirstProperty(propertySelector.getValue());
        } else {
            currentProperties.setSecondProperty(propertySelector.getValue());
        }

        controller.propertyChange(null);
    }
}
