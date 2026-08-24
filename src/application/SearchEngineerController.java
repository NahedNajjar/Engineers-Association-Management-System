package application;

import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ResourceBundle;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class SearchEngineerController implements Initializable {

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
                e.printStackTrace();
            }
        });

        goBack.setOnAction(event -> {
            try {
                DBUtitls.changeScene(event, "Dashboard.fxml", "Logged In", null);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public void GetPro2() throws Exception {
        String query = "SELECT * FROM Engineer WHERE EngineerID = ?";
        DBConn dbHandler = DBConn.getDefault();

        try (Connection connection = dbHandler.connectDB();
             PreparedStatement pstmt = connection.prepareStatement(query)) {
            pstmt.setInt(1, Integer.valueOf(Search.getText()));
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Engineer emp = new Engineer(
                        rs.getInt("EngineerID"),
                        rs.getString("fullName"),
                        rs.getString("gender"),
                        rs.getString("maritalStatus"),
                        rs.getString("placeOfBirth"),
                        rs.getString("dateOfBirth"),
                        rs.getInt("IDNumber"),
                        rs.getString("buildingNumber"),
                        rs.getString("neighborhood"),
                        rs.getString("street"),
                        rs.getString("cityOrVillage"),
                        rs.getString("mailbox"),
                        rs.getString("email"),
                        rs.getString("branch"),
                        rs.getFloat("avarage"),
                        rs.getInt("GraduationYear"),
                        rs.getString("countryOrAgencyIssued"),
                        rs.getString("universityName"),
                        rs.getString("dateOfGraduation"),
                        rs.getString("universityLocation"),
                        rs.getString("portfolio"),
                        rs.getString("generalSpecialization"),
                        rs.getString("specificSpecialization"),
                        rs.getInt("universityID"),
                        rs.getInt("startYear"),
                        rs.getInt("endYear"),
                        rs.getInt("totalCreditsHours"),
                        rs.getInt("totalEngineeringHours"),
                        rs.getString("nameOfGraduationProject"),
                        rs.getInt("OrgID"),
                        rs.getInt("memberShipID"),
                        rs.getString("jobSituation")
                    );

                    textArea.clear();
                    textArea.appendText("--------------------\n");
                    textArea.appendText(emp.toString() + "\n");
                    textArea.appendText("--------------------\n");
                } else {
                    textArea.clear();
                    textArea.appendText("Engineer not found.");
                }
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            textArea.clear();
            textArea.appendText("An error occurred while searching for the engineer.");
        }
    }
}