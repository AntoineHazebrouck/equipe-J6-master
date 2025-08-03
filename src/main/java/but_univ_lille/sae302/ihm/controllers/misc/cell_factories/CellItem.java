package but_univ_lille.sae302.ihm.controllers.misc.cell_factories;

import java.util.Map.Entry;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;

public class CellItem implements Entry<Text, TextField> {
	private Text key;
	private TextField value;
	public CellItem(Text key, TextField value) {
		this.key = key;
		this.value = value;
	}

	public CellItem(String key)
	{
		this.key = new Text(key);
		this.value = new TextField();
	}
	@Override
	public Text getKey() {
		return key;
	}
	@Override
	public TextField getValue() {
		return value;
	}
	@Override
	public TextField setValue(TextField value) {
		TextField temp = this.value;
		this.value = value;
		return temp;
	}

		
}
