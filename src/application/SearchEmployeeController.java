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
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;

public class SearchEmployeeController implements Initializable {

	@FXML
	private TextField Search;

	@FXML

	private Button searchBtn;

	@FXML

	private Button goBack;

	@FXML

	private TextArea textArea;

	@Override
	public void initialize(URL location, ResourceBundle resources) {
		searchBtn.setOnAction(event -> {
			try {
				GetPro2();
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

	public void GetPro2() throws Exception {
		String query = "SELECT * FROM Employee WHERE EmployeeID = ?";
		DBConn dbHandler =DBConn.getDefault();
		Employee emp = null; // Declare and initialize emp here
		textArea.clear();
		try {
			Connection connection = dbHandler.connectDB();
			PreparedStatement pstmt = connection.prepareStatement(query);
			pstmt.setInt(1, Integer.valueOf(Search.getText()));

			try (ResultSet rs = pstmt.executeQuery()) {
				if (rs.next()) {
					emp = new Employee(rs.getInt("EmployeeID"), rs.getString("fullName"), rs.getInt("managerID"),
							rs.getString("gender"), rs.getString("maritalStatus"), rs.getString("cityOrVillage"),
							rs.getString("street"), rs.getString("email"));
				}
				connection.close();
			}

			if (emp != null) {
				textArea.appendText("--------------------" + "\n");
				textArea.appendText(emp.toString() + "\n");
				

			} else {
				textArea.appendText("Employee not found.");
			}
		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
		}
	}

}