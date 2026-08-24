package application;


import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.collections.FXCollections;

public class AppointmentController {

    @FXML private TextField patientNameField;
    @FXML private DatePicker datePicker;
    @FXML private ComboBox<String> timeSlotComboBox;
    @FXML private Button submitButton;

    @FXML
    private void initialize() {
        // Set the available time slots in the ComboBox
        timeSlotComboBox.setItems(FXCollections.observableArrayList(
                "9:00 AM - 10:00 AM",
                "10:00 AM - 11:00 AM",
                "11:00 AM - 12:00 PM",
                "1:00 PM - 2:00 PM",
                "2:00 PM - 3:00 PM"
        ));
    }

}
