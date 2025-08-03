package but_univ_lille.sae302;

import java.io.IOException;

import but_univ_lille.sae302.ihm.views.MainView;
import but_univ_lille.sae302.model.computing.Classifier;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {
    public static void main(String[] args) {
        launch(args);
    }

    public static Stage primaryStage;
    public static Classifier model;

    @Override
    public void start(Stage stage) throws IOException {
        primaryStage = new MainView();
    }


}
