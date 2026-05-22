module org.example.dialog {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.dialog to javafx.fxml;
    exports org.example.dialog;
}