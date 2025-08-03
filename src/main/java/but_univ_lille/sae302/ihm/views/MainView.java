package but_univ_lille.sae302.ihm.views;

import java.io.FileInputStream;
import java.io.IOException;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class MainView extends Stage {
    public MainView() throws IOException {
        FXMLLoader loader = new FXMLLoader();

        String fxmlDocPath = "./src/main/ressources/templates/main.fxml";
        FileInputStream fxmlStream = new FileInputStream(fxmlDocPath);

        Pane pane = (Pane) loader.load(fxmlStream);
        Scene scene = new Scene(pane);
        // primaryStage = stage;
        this.setResizable(false);
        this.setScene(scene);
        this.setTitle("main page");
        this.show();
    }    
}
