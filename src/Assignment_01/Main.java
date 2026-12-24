package Assignment_01;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.net.URL;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {

        URL fxmlLocation = Main.class.getResource(
                "/Assignment_01/Main_View.fxml"
        );

        if (fxmlLocation == null) {
            throw new IllegalStateException(
                    "MainView.fxml file not found!"
            );
        }

        Parent root = FXMLLoader.load(fxmlLocation);

        Scene scene = new Scene(root);

        primaryStage.setTitle(
                "Student Grades Management System"
        );

        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}