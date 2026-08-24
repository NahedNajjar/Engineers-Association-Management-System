package application;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TreeItem;
import javafx.scene.control.TreeView;

import java.awt.Menu;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;

public class EmployeeController implements Initializable {

    @FXML
     TreeView<String> treeView;

    @FXML
    private Button btn_goBack;

    @FXML
    private Label gender;

    @FXML
    private Label maritalStatus;

    @FXML
    private Label cityOrVillage;

    @FXML
    private Label street;

    @FXML
    private Label email;

    @FXML
    private MenuItem addEmp;

    @FXML
    private MenuItem updatEmp;

    @FXML
    private MenuItem deletEmp;

    @FXML
    private MenuItem searchEmp;
    @FXML
    private Menu menue;
    

    private Map<TreeItem<String>, Employee> treeItemEmployeeMap = new HashMap<>();

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        btn_goBack.setOnAction(event -> {
            DBUtitls.changeScene(event, "Dashboard.fxml", "Logged In", null);
        });
        addEmp.setOnAction(event -> {
            DBUtitls.changeScene3(event, "AddEmployeeForm.fxml", "Add Employee", null);
        });

        updatEmp.setOnAction(event -> {
            DBUtitls.changeScene(event, "UpdateEmployeeSearch.fxml", "Update Employee", null);
        });

        deletEmp.setOnAction(event -> {
            DBUtitls.changeScene4(event, "DeleteEmployeeForm.fxml", "Delete Employee", null);
        });

        searchEmp.setOnAction(event -> {
            DBUtitls.changeScene4(event, "SearchEmployeeForm.fxml", "Search Employee", null);
        });

        // Initialize the tree view with employee data
        DBConn dbHandler =DBConn.getDefault();
        TreeItem<String> rootItem = new TreeItem<>("Employees");

        try {
            Map<Integer, List<Employee>> hierarchy = dbHandler.getEmployeesHierarchy();
            buildTree(rootItem, hierarchy, 0);
        } catch (Exception e) {
            e.printStackTrace();
        }

        treeView.setRoot(rootItem);

        // Set event listener for tree item clicks
        treeView.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                displayEmployeeDetails(newValue);
            }
        });
    }

    public void buildTree(TreeItem<String> parentItem, Map<Integer, List<Employee>> hierarchy, int managerId) {
        if (hierarchy.containsKey(managerId)) {
            for (Employee emp : hierarchy.get(managerId)) {
                TreeItem<String> item = new TreeItem<>(emp.getName());
                treeItemEmployeeMap.put(item, emp); // Store employee object in the map
                parentItem.getChildren().add(item);
                buildTree(item, hierarchy, emp.getId());
            }
        }
    }

    private void displayEmployeeDetails(TreeItem<String> selectedItem) {
        // Get the Employee object from the map
        Employee selectedEmployee = treeItemEmployeeMap.get(selectedItem);
        if (selectedEmployee != null) {
            // Display employee details
            gender.setText(selectedEmployee.getGender());
            maritalStatus.setText(selectedEmployee.getMaritalStatus());
            cityOrVillage.setText(selectedEmployee.getCity());
            street.setText(selectedEmployee.getStreet());
            email.setText(selectedEmployee.getEmail());
        }
    }
}