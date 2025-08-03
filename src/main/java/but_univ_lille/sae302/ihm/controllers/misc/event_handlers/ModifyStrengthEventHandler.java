package but_univ_lille.sae302.ihm.controllers.misc.event_handlers;

import but_univ_lille.sae302.ihm.controllers.misc.CurrentProperties;
import but_univ_lille.sae302.model.computing.Classifier;
import but_univ_lille.sae302.model.computing.DistanceEuclidienne;
import but_univ_lille.sae302.model.computing.Normalizer;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;

public class ModifyStrengthEventHandler implements EventHandler<ActionEvent> {
	private CurrentProperties currentProperties;
	private TextField nbNeighborsForStrenght;
	private TextField percentageToTest;
	private Classifier model;
	private Normalizer norm;
	private Text strengthText;

	public ModifyStrengthEventHandler(CurrentProperties currentProperties,
			TextField nbNeighborsForStrenght, TextField percentageToTest, Classifier model,
			Normalizer norm, Text strengthText) {
		this.currentProperties = currentProperties;
		this.nbNeighborsForStrenght = nbNeighborsForStrenght;
		this.percentageToTest = percentageToTest;
		this.model = model;
		this.norm = norm;
		this.strengthText = strengthText;
	}

	public void setModel(Classifier model)
	{
		this.model = model;
	}

	@Override
	public void handle(ActionEvent event) {
		if (!currentProperties.getActualClass().isNull()) {
			// add dans les properties
			currentProperties
					.setNbNeighborsForStrenght(Integer.parseInt(nbNeighborsForStrenght.getText()));
			currentProperties.setPercentageToTest(Double.parseDouble(percentageToTest.getText()));
	
			// add dans l'ihm
			double strength = model.getTotalStrength(currentProperties.getNbNeighborsForStrenght(),
					currentProperties.getPercentageToTest(), norm, new DistanceEuclidienne());
	
			strengthText.setText("" + strength);
		}
	}
}


