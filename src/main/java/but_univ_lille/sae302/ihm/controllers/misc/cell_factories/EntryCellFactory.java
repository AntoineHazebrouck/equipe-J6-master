package but_univ_lille.sae302.ihm.controllers.misc.cell_factories;

import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.layout.HBox;
import javafx.util.Callback;

public class EntryCellFactory implements Callback<ListView<CellItem>, ListCell<CellItem>> {
    @Override
    public ListCell<CellItem> call(ListView<CellItem> param) {
        return new ListCell<CellItem>() {
            @Override
            protected void updateItem(CellItem item, boolean empty) {
                super.updateItem(item, empty);
                setText(null);
                setGraphic(null);
                if (item != null) {
                    setText(null);
                    HBox row = new HBox();
                    row.getChildren().add(item.getKey());
                    row.getChildren().addAll(item.getValue());
                    setGraphic(row);
                }
            }
        };
    }
}

