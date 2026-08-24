package application;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ResourceBundle;

public class LoginController implements Initializable {

    @FXML
    private TextField tf_username;

    @FXML
    private TextField tf_password;
    @FXML
    
    private Button btn_LogIn;
    @FXML
    private Button btn_signUp;
	
	public void initialize(URL arg0, ResourceBundle arg1) {

		btn_LogIn.setOnAction(new EventHandler<ActionEvent>() {

			@Override
			public void handle(ActionEvent event) {
				DBUtitls.logInUser(event, tf_username.getText(), tf_password.getText());
			}

		});
		
		btn_signUp.setOnAction(new EventHandler<ActionEvent>() {

			@Override
			public void handle(ActionEvent event) {
				DBUtitls.changeScene(event, "SignUpScreen.fxml", "Sign Up", null);
			}

		});
}
}