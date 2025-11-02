package collection;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class LoginFormController {

    final String userName = "Admin";
    final String passworld = "123456";
    @FXML
    private PasswordField txtPassword;

    @FXML
    private TextField txtUserName;

    @FXML
    void loginOnAction(ActionEvent event) throws IOException {
        if (txtUserName.getText().equals(userName) && txtPassword.getText().equals(passworld) ){

            Stage stage = new Stage();
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("../view/HomePageFXML.fxml"))));
            stage.show();
        }else {
            new Alert(Alert.AlertType.CONFIRMATION,"Wrong Input And Try Again");
        }

    }

}
