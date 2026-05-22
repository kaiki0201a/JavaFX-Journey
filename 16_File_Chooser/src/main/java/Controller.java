import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.scene.image.Image;
import java.io.File;

public class Controller {
    @FXML
    private AnchorPane ap;
    @FXML
    private ImageView imageView;

    public void ChooseImage(ActionEvent event){
        // Lấy cáu cửa sổ hiện tại cái làm sân khấu
        Stage stage = (Stage) ap.getScene().getWindow();
        // Mở hộp chọn file
        FileChooser fc = new FileChooser();
        fc.setTitle("Choose a image");
        // Bộ lọc file ảnh
        FileChooser.ExtensionFilter imageFilter = new FileChooser.ExtensionFilter("Image Files", "*.jpg", "*.png");
        fc.getExtensionFilters().addAll(imageFilter);
        // Cho hộp thoaị chỉ hiển thị file ảnh

        File file = fc.showOpenDialog(stage);
        if (file != null){
            Image image = new Image(file.toURI().toString(), 150, 200, false, true);
            imageView.setImage(image);
        }

    }
}
