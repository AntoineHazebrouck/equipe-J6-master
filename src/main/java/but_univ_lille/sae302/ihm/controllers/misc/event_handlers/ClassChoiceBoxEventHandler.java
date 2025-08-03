package but_univ_lille.sae302.ihm.controllers.misc.event_handlers;

import java.beans.PropertyChangeListener;

import but_univ_lille.sae302.ihm.controllers.misc.CurrentProperties;
import but_univ_lille.sae302.model.computing.Column;
import but_univ_lille.sae302.model.datas.contained_classes.ClassContainer;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.ChoiceBox;

public class ClassChoiceBoxEventHandler implements EventHandler<ActionEvent> {
    private ChoiceBox<ClassContainer> classSelector;
    private PropertyChangeListener controller;
    private CurrentProperties couple;
    private ChoiceBox<Column> xPropertyChoiceBox;
    private ChoiceBox<Column> yPropertyChoiceBox;

    public ClassChoiceBoxEventHandler(PropertyChangeListener controller,
            ChoiceBox<ClassContainer> classSelector,

            CurrentProperties currentProperties, ChoiceBox<Column> xPropertyChoiceBox,
            ChoiceBox<Column> yPropertyChoiceBox) {

        this.controller = controller;
        this.couple = currentProperties;
        this.classSelector = classSelector;
        this.xPropertyChoiceBox = xPropertyChoiceBox;
        this.yPropertyChoiceBox = yPropertyChoiceBox;
    }

    @Override
    public void handle(ActionEvent event) {
        couple.setActualClass(classSelector.getValue());

        xPropertyChoiceBox.setValue(null);
        yPropertyChoiceBox.setValue(null);

        controller.propertyChange(null);
    }

}
