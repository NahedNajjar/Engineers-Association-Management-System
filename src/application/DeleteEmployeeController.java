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

public class DeleteEmployeeController implements Initializable{

	@FXML
	private TextField DeletePe;

	@FXML

	private Button deleteBtn;
	@FXML
	private Button goBack;

	
	   @Override
	    public void initialize(URL location, ResourceBundle resources) {
		   deleteBtn.setOnAction(event -> {
			   try {
				   DeleteEmp();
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

	   public void DeleteEmp() throws Exception {
		    try {
		        DBConn dbHandler = DBConn.getDefault();
		        Connection connection = dbHandler.connectDB();
		        
		        // Step 1: Set the managerID to NULL for employees who have the employee to be deleted as their manager
		        PreparedStatement updateManagerStmt = connection.prepareStatement(
		                "UPDATE Employee SET managerID = NULL WHERE managerID = ?");
		        updateManagerStmt.setInt(1, Integer.valueOf(DeletePe.getText()));
		        updateManagerStmt.executeUpdate();
		        updateManagerStmt.close();
		        
		        // Step 2: Delete the employee
		        PreparedStatement statement = connection.prepareStatement(
		                "DELETE FROM Employee WHERE EmployeeID = ?");
		        statement.setInt(1, Integer.valueOf(DeletePe.getText()));
		        int affectedRows = statement.executeUpdate();
		        
		        if (affectedRows > 0) {
		            System.out.println("Employee deleted successfully.");
		        } else {
		            System.out.println("No employee found with the given ID.");
		        }
		        
		        statement.close();
		        connection.close();
		    } catch (SQLException | ClassNotFoundException e) {
		        e.printStackTrace();
		    }
		}


}
