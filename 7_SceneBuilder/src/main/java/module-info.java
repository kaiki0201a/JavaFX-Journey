module org.example.__scenebuilder {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.__scenebuilder to javafx.fxml;
    exports org.example.__scenebuilder;
}