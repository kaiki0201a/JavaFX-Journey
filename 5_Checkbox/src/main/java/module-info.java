module org.example.__checkbox {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.__checkbox to javafx.fxml;
    exports org.example.__checkbox;
}