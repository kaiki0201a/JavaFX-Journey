module org.example.__property {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.__property to javafx.fxml;
    exports org.example.__property;
}