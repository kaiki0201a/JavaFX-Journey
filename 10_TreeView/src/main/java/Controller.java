import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TreeItem;
import javafx.scene.control.TreeView;

import java.net.URL;
import java.util.ResourceBundle;

public class Controller implements Initializable {
    @FXML TreeView<String> treeView;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        TreeItem<String> root = new TreeItem<>();
        TreeItem<String> JavaFXTutorials = new TreeItem<>("JavaFXTutorials");
        TreeItem<String> sample = new TreeItem<>("sample");
        TreeItem<String> Main1 = new TreeItem<>("Main1");
        TreeItem<String> Main2 = new TreeItem<>("Main2");
        TreeItem<String> Main3 = new TreeItem<>("Main3");

        sample.getChildren().addAll(Main1, Main2, Main3);
        JavaFXTutorials.getChildren().addAll(sample);
        root.getChildren().addAll(JavaFXTutorials);

        root.setExpanded(true);
        sample.setExpanded(true);

        treeView.setRoot(root);
        treeView.setShowRoot(false);

        treeView.getSelectionModel().selectedItemProperty().addListener((observable, old, newValue) -> {
            System.out.println(newValue.getValue());
        });

    }
}
