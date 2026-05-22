module org.example.change_scene {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.change_scene to javafx.fxml;
    exports org.example.change_scene;
}