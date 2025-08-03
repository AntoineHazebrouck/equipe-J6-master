package but_univ_lille.sae302.ihm.controllers.misc.event_handlers;

import but_univ_lille.sae302.ihm.controllers.misc.cell_factories.CellItem;
import but_univ_lille.sae302.model.computing.Classifier;
import but_univ_lille.sae302.model.computing.Normalizer;
import but_univ_lille.sae302.model.datas.contained_classes.ClassContainer;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

public class FormEventHandler implements EventHandler<ActionEvent> {
	private Classifier model;
	private ListView<CellItem> addForm;
	private Normalizer norm;
	private TextField nbNeighborsToAdd;

	public FormEventHandler(Classifier model, ListView<CellItem> addForm, Normalizer norm,
			TextField nbNeighborsToAdd) {
		this.model = model;
		this.addForm = addForm;
		this.norm = norm;
		this.nbNeighborsToAdd = nbNeighborsToAdd;
	}

	@Override
	public void handle(ActionEvent event) {
		StringBuilder instructions = new StringBuilder();
		instructions.append(model.getCurrentClass().name() + " ");
		for (CellItem formItem : addForm.getItems()) {
			instructions.append(formItem.getValue().getText() + " ");
		}
		instructions.append("New");
		model.add(ClassContainer.create(instructions.toString(), model, norm,
				Integer.parseInt(nbNeighborsToAdd.getText()), true));
	}
}
