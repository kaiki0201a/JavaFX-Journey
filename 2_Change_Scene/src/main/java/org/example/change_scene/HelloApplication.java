package org.example.change_scene;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    Stage window;
    Scene scene1, scene2;

    @Override
    public void start(Stage stage) throws IOException {
        window = stage;
        // Scene1
        Label label = new Label("Welcome to Fushi");
        Button button1 = new Button("Go to course");
        button1.setOnAction(event -> {
            window.setScene(scene2);
                });
        VBox layout1 = new VBox();
        layout1.getChildren().addAll(label, button1);
        scene1 = new Scene(layout1, 200, 300);

        // Scene2
        Button button2 = new Button("Go back");
        button2.setOnAction(event -> {
            window.setScene(scene1);
        });
        StackPane layout2 = new StackPane();
        layout2.getChildren().addAll(button2);
        scene2 = new Scene(layout2, 300, 200);

        window.setScene(scene1);
        window.show();
    }
}
