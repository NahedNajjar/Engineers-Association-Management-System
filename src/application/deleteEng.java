package application;

import java.awt.Menu;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ResourceBundle;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;


import java.awt.Menu;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ResourceBundle;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;

public class deleteEng implements Initializable{

	@FXML
	private TextField DeleteP;

	@FXML

	private Button deleteBtn;
	@FXML
	private Button goBack;

	
	   @Override
	    public void initialize(URL location, ResourceBundle resources) {
		   deleteBtn.setOnAction(event -> {
			   try {
				   DeletePro();
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	        });
		   
			goBack.setOnAction(event -> {
				try {
					DBUtitls.changeScene(event, "Dashboard.fxml", "Logged In", null);
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			});
	
	   }

	   public void DeletePro() throws Exception {
			try {
				DBConn dbHandler =DBConn.getDefault();
		         Connection connection = dbHandler.connectDB();
		         PreparedStatement statement = connection.prepareStatement(
		                 "DELETE FROM Engineer WHERE EngineerID = ?");
		         statement.setInt(1, Integer.valueOf(DeleteP.getText()));
		         int affectedRows = statement.executeUpdate();

		         if (affectedRows > 0) {
		             System.out.println("Project deleted successfully.");
		         } else {
		             System.out.println("No project found with the given ID.");
		         }
		         statement.close();
		         connection.close();
			}catch (SQLException | ClassNotFoundException e) {
			    e.printStackTrace();
			}
		}


}