package but_univ_lille.sae302.ihm.controllers;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.ResourceBundle;
import java.util.Set;

import but_univ_lille.sae302.ihm.controllers.misc.Converter;
import but_univ_lille.sae302.ihm.controllers.misc.CurrentProperties;
import but_univ_lille.sae302.ihm.controllers.misc.cell_factories.CellItem;
import but_univ_lille.sae302.ihm.controllers.misc.cell_factories.EntryCellFactory;
import but_univ_lille.sae302.ihm.controllers.misc.event_handlers.ClassChoiceBoxEventHandler;
import but_univ_lille.sae302.ihm.controllers.misc.event_handlers.FormEventHandler;
import but_univ_lille.sae302.ihm.controllers.misc.event_handlers.ModifyStrengthEventHandler;
import but_univ_lille.sae302.ihm.controllers.misc.event_handlers.PointClickedEventHandler;
import but_univ_lille.sae302.ihm.controllers.misc.event_handlers.XYChoiceBoxEventHandler;
import but_univ_lille.sae302.model.computing.ClassicNormalizer;
import but_univ_lille.sae302.model.computing.Classifier;
import but_univ_lille.sae302.model.computing.Column;
import but_univ_lille.sae302.model.computing.Normalizer;
import but_univ_lille.sae302.model.datas.classes.Iris;
import but_univ_lille.sae302.model.datas.contained_classes.ClassContainer;
import but_univ_lille.sae302.model.datas.contained_classes.NullContainer;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.chart.XYChart.Data;
import javafx.scene.chart.XYChart.Series;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.control.TreeItem;
import javafx.scene.control.TreeView;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class MainController implements Initializable, PropertyChangeListener {
    protected Stage mainView;
    protected Classifier model;
    protected Normalizer norm;

    protected CurrentProperties currentProperties;

    @FXML
    protected XYChart<Number, Number> chart;
    protected ObservableList<Series<Number, Number>> series;

    @FXML
    protected NumberAxis xAxis;
    @FXML
    protected NumberAxis yAxis;

    @FXML
    protected TreeView<String> selectedData;
    public static TreeItem<String> root;

    @FXML
    public Button strengthButton;

    @FXML
    public ChoiceBox<Column> xPropertyChoiceBox;
    @FXML
    public ChoiceBox<Column> yPropertyChoiceBox;

    @FXML
    protected ChoiceBox<ClassContainer> beingClassifiedChoiceBox;
    @FXML
    public ListView<CellItem> addForm;
    @FXML
    public TextField nbNeighborsToAdd;
    @FXML
    public Button formButton;

    @FXML
    public TextField nbNeighborsForStrenght;
    @FXML
    public TextField percentageToTest;
    @FXML
    public Text strengthText;

    private ModifyStrengthEventHandler strengthEvent;

    @Override
    public void initialize(URL arg0, ResourceBundle arg1) {
        model = new Classifier();
        model.addListener(this);
        norm = new ClassicNormalizer();


        // prop actuelles
        currentProperties = new CurrentProperties();
        currentProperties.setActualClass(new NullContainer());

        // setup le bouton pour changer de classe
        beingClassifiedChoiceBox.getItems().addAll(ClassContainer.getAllClasses());
        beingClassifiedChoiceBox
                .setOnAction(new ClassChoiceBoxEventHandler(this, beingClassifiedChoiceBox,
                        currentProperties, xPropertyChoiceBox, yPropertyChoiceBox));

        // event handlers sur les boutons pour changer de colonnes
        xPropertyChoiceBox.setOnAction(
                new XYChoiceBoxEventHandler(this, xPropertyChoiceBox, currentProperties, true));
        yPropertyChoiceBox.setOnAction(
                new XYChoiceBoxEventHandler(this, yPropertyChoiceBox, currentProperties, false));


        // event handlers sur le bouton confirmation pour la robustesse
        strengthEvent = new ModifyStrengthEventHandler(currentProperties, nbNeighborsForStrenght,
                percentageToTest, model, norm, strengthText);
        strengthButton.setOnAction(strengthEvent);

        // cell factory pour le formulaire
        addForm.setCellFactory(new EntryCellFactory());

        // event handler sur le bouton confirmation pour l'ajout d'une donnée
        formButton.setOnAction(new FormEventHandler(model, addForm, norm, nbNeighborsToAdd));

        // setup la treeView des items selectionnés
        root = new TreeItem<>("");
        selectedData.setRoot(root);
        selectedData.setShowRoot(false);

        propertyChange(null);
    }

    @FXML
    public void testAction() throws IllegalStateException {
        model.add(new Iris(3.0, 3.0, 3.0, 3.0, "Setosa"));
    }

    @Override
    public void propertyChange(PropertyChangeEvent evt) {
        model.setCurrentClass(currentProperties.getActualClass());

        strengthEvent.setModel(model);
        selectTwoDefaultColumns();
        fillXYChoiceBoxesWithoutDoubling();
        removeColumnsThatDontBelongToCurrentClass();
        displayMainData();
        setUpPointClickedEvents();
        fillFormColumns();
    }

    private void fillFormColumns() {
        addForm.getItems().clear();
        if (!currentProperties.getActualClass().isNull()) {
            List<CellItem> columns = new ArrayList<>();
            for (Column column : currentProperties.getActualClass().getProperties()) {
                columns.add(new CellItem(column.getName()));
            }
            addForm.getItems().addAll(columns);
        }
    }

    private void setUpPointClickedEvents() {
        Set<Data<Number, Number>> selectedPoints = getAllPoints();
        for (XYChart.Data<Number, Number> data : selectedPoints) {
            data.getNode().setOnMouseClicked(new PointClickedEventHandler(selectedPoints,
                    currentProperties, data, selectedData));
        }
    }

    private void displayMainData() {
        chart.setTitle(currentProperties.getActualClass().toString());
        if (!currentProperties.getActualClass().isNull()) {

            chart.getXAxis().setLabel(currentProperties.getFirstProperty().getName());
            chart.getYAxis().setLabel(currentProperties.getSecondProperty().getName());

            series = new Converter(model).getSeries(currentProperties);
            chart.setData(series);

        }
    }

    private void selectTwoDefaultColumns() {
        if (!currentProperties.getActualClass().isNull()) {
            if (xPropertyChoiceBox.getValue() == null) {
                currentProperties.setFirstProperty(
                        currentProperties.getActualClass().getProperties().get(0));
            }
            if (yPropertyChoiceBox.getValue() == null) {
                currentProperties.setSecondProperty(
                        currentProperties.getActualClass().getProperties().get(0));
            }
        }
    }

    private void fillXYChoiceBoxesWithoutDoubling() {
        if (!currentProperties.getActualClass().isNull()) {
            for (Column column : currentProperties.getActualClass().getProperties()) {
                if (!xPropertyChoiceBox.getItems().contains(column)) {
                    xPropertyChoiceBox.getItems().add(column);
                }
                if (!yPropertyChoiceBox.getItems().contains(column)) {
                    yPropertyChoiceBox.getItems().add(column);
                }
            }
        }
    }

    private void removeColumnsThatDontBelongToCurrentClass() {
        List<Column> toBeRemoved = new ArrayList<>();
        for (Column column : xPropertyChoiceBox.getItems()) {
            // si les prop de la classe contiennent pas la colonne
            if (!currentProperties.getActualClass().getProperties().contains(column)) {
                toBeRemoved.add(column);
            }
        }
        xPropertyChoiceBox.getItems().removeAll(toBeRemoved);
        yPropertyChoiceBox.getItems().removeAll(toBeRemoved);
    }

    private Set<Data<Number, Number>> getAllPoints() // liste de points du scatterchart
    {
        Set<Data<Number, Number>> points = new HashSet<>();
        if (!currentProperties.getActualClass().isNull()) {
            for (Series<Number, Number> aSeries : series) {
                for (Data<Number, Number> point : aSeries.getData()) {
                    points.add(point);
                }
            }
        }

        return points;
    }
}
