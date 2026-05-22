module org.example.alert {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.alert to javafx.fxml;
    exports org.example.alert;
}