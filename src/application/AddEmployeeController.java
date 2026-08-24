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

public class AddEmployeeController implements Initializable{

	@FXML
	private TextField IdManager;

	@FXML
	private TextField Name;

	@FXML
	private TextField gender;

	@FXML
	private TextField maritalStatus;

	@FXML
	private TextField placeOfBirth;

	@FXML
	private TextField datOfBirth;

	@FXML
	private TextField IdNum;

	@FXML
	private TextField cityOrVillage;

	@FXML
	private TextField buildingNum;

	@FXML
	private TextField neighborhood;
	@FXML
	private TextField Street, mailBox, email, GraduationYear,dateOfGraduation;

	@FXML
	private Text	universityNameText, universityLocation;
	@FXML

	private Button insert;
	@FXML
	private Button goBack;

	
	   @Override
	    public void initialize(URL location, ResourceBundle resources) {
		   insert.setOnAction(event -> {
			   try {
				   addProject();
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

	   public void addProject() throws Exception {
		    DBConn dbHandler = DBConn.getDefault();
		    ResultSet generatedKeys = null;
		    try {
		        Connection connection = dbHandler.connectDB();

		        // Check if managerID exists
		        int managerID = Integer.parseInt(IdManager.getText());
		        PreparedStatement checkManagerStmt = connection.prepareStatement("SELECT EmployeeID FROM Employee WHERE EmployeeID = ?");
		        checkManagerStmt.setInt(1, managerID);
		        ResultSet managerResultSet = checkManagerStmt.executeQuery();

		        if (!managerResultSet.next()) {
		            throw new SQLException("Manager ID does not exist: " + managerID);
		        }

		        // Insert into Employee table
		        PreparedStatement statement = connection.prepareStatement(
		                "INSERT INTO Employee (managerID, fullName, gender, maritalStatus, placeOfBirth, dateOfBirth, IDNumber, cityOrVillage, buildingNumber, neighborhood, street, mailBox, email, GraduationYear, universityName, dateOfGraduation, universityLocation) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
		        statement.setInt(1, managerID);
		        statement.setString(2, Name.getText());
		        statement.setString(3, gender.getText());
		        statement.setString(4, maritalStatus.getText());
		        statement.setString(5, placeOfBirth.getText());
		        statement.setString(6, datOfBirth.getText());
		        statement.setString(7, IdNum.getText());
		        statement.setString(8, cityOrVillage.getText());
		        statement.setString(9, buildingNum.getText());
		        statement.setString(10, neighborhood.getText());
		        statement.setString(11, Street.getText());
		        statement.setString(12, mailBox.getText());
		        statement.setString(13, email.getText());
		        statement.setInt(14, Integer.parseInt(GraduationYear.getText()));
		        statement.setString(15, universityNameText.getText());
		        statement.setString(16, dateOfGraduation.getText());
		        statement.setString(17, universityLocation.getText());
		        statement.executeUpdate();

		        statement.close();
		        connection.close();
		    } catch (SQLException | ClassNotFoundException e) {
		        e.printStackTrace();
		    } finally {
		        if (generatedKeys != null) {
		            try {
		                generatedKeys.close();
		            } catch (SQLException e) {
		                e.printStackTrace();
		            }
		        }
		    }
		}

		
	
}