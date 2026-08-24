package application;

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

public class AddEng implements Initializable {

	@FXML
	private TextField IdEng;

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
	private TextField Street, mailBox, email, GraduationYear, dateOfGraduation;

	@FXML
	private TextField highSchoolBranch, highSchoolAvg, country;

	@FXML
	private TextField universityNameText, universityLocation, port, genS, specS, UnverID, UnverStartDate, UnverEndDate,
			totalHour, enghour, memberShipID, OrgID, jobSit, nameOfGraduationProject;
	@FXML

	private Button insert;

	@Override
	public void initialize(URL location, ResourceBundle resources) {
		insert.setOnAction(event -> {
			try {
				addPro();
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		});

	}
	public void addPro() throws Exception {
	    DBConn dbHandler = DBConn.getDefault();
	    try {
	        Connection connection = dbHandler.connectDB();

	        // Check if OrgID exists
	        int orgID = Integer.parseInt(OrgID.getText());
	        PreparedStatement checkOrgIDStatement = connection.prepareStatement("SELECT COUNT(*) FROM organization WHERE OrgID = ?");
	        checkOrgIDStatement.setInt(1, orgID);
	        ResultSet resultSet = checkOrgIDStatement.executeQuery();
	        if (resultSet.next() && resultSet.getInt(1) == 0) {
	            throw new Exception("OrgID does not exist in the organization table.");
	        }

	        // Check if memberShipID exists
	        int membershipID = Integer.parseInt(memberShipID.getText());
	        PreparedStatement checkMembershipIDStatement = connection.prepareStatement("SELECT COUNT(*) FROM membership WHERE memberShipID = ?");
	        checkMembershipIDStatement.setInt(1, membershipID);
	        ResultSet resultSet2 = checkMembershipIDStatement.executeQuery();
	        if (resultSet2.next() && resultSet2.getInt(1) == 0) {
	            throw new Exception("memberShipID does not exist in the membership table.");
	        }

	        // Insert into Engineer table
	        PreparedStatement statement = connection.prepareStatement(
	            "INSERT INTO Engineer (EngineerID, fullName, gender, maritalStatus, placeOfBirth, dateOfBirth, IDNumber, cityOrVillage, buildingNumber, neighborhood, street, mailBox, email, GraduationYear, universityName, dateOfGraduation, universityLocation, branch, avarage, countryOrAgencyIssued, portfolio, generalSpecialization, specificSpecialization, universityID, startDate, endDate, totalCreditsHours, totalEngineeringHours, nameOfGraduationProject, OrgID, memberShipID, jobSituation) "
	            + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)"
	        );
	        statement.setInt(1, Integer.parseInt(IdEng.getText()));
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
	        statement.setString(18, highSchoolBranch.getText());
	        statement.setFloat(19, Float.parseFloat(highSchoolAvg.getText()));
	        statement.setString(20, country.getText());
	        statement.setString(21, port.getText());
	        statement.setString(22, genS.getText());
	        statement.setString(23, specS.getText());
	        statement.setInt(24, Integer.parseInt(UnverID.getText()));
	        statement.setString(25, UnverStartDate.getText());
	        statement.setString(26, UnverEndDate.getText());
	        statement.setInt(27, Integer.parseInt(totalHour.getText()));
	        statement.setInt(28, Integer.parseInt(enghour.getText()));
	        statement.setString(29, nameOfGraduationProject.getText());
	        statement.setInt(30, orgID);
	        statement.setInt(31, membershipID);
	        statement.setString(32, jobSit.getText());

	        statement.executeUpdate();

	        statement.close();
	        connection.close();
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
}