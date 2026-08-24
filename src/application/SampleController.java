package application;

import java.io.IOException;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class SampleController {
	private Stage stage;
	private Scene scene;
	private Parent root;
	private DBConn dbConn;
	public Button GoBEng;
	public TextField IDEmployee=new TextField() ;
	public TextField NameEmployee=new TextField();
	public TextField managerId=new TextField();
	public TextField gender=new TextField();
	public TextField maritalStatus=new TextField();
	public TextField cityOrVillage=new TextField();
	public TextField street=new TextField();
	public TextField email=new TextField();
	public TextField UpEm=new TextField();
	public TextField T;
	public TextField ID;
	public TextField Search;
	public TextArea textArea=new TextArea();
	public TextField Name;
	public TextField Gov;
	public TextField Address;
	public TextField StartDate;
	public TextField EndDate;
	public TextField proDe;
	public TextField Iphase;
	public TextField EngId;
	public TextField NOP;
	public TextField IAmount;
	public TextField IDU=new TextField() ;
	public TextField NameU=new TextField();
	public TextField GovU=new TextField();
	public TextField Tdate=new TextField();
	public TextField Sap=new TextField();
	public TextField AddressU=new TextField();
	public TextField StartDateU=new TextField();
	public TextField EndDateU=new TextField();
	public TextField proDeU=new TextField();
	public TextField IphaseU=new TextField();
	public TextField EngIdU=new TextField();
	public TextField NOPU=new TextField();
	public TextField IAmountU=new TextField();
	public TextField IDP;
	public TextField newValue;
	public TextField DeleteP;
	public TableView <Project>tableView=new TableView<Project>();
	public ComboBox<String> combo=new ComboBox<String>() ;
	static Project selectedProject=new Project();
	static Employee SelectedEmployee=new Employee();
	public TableColumn<Project, Integer> pid=new TableColumn<>();
	public TableColumn<Project, Integer> income=new TableColumn<>();;
	public TableColumn<Project, Integer> Expense=new TableColumn<>();;
	public TableColumn<Project, String> namep=new TableColumn<>();;
	public TableColumn<Project, String> projectGovernorate=new TableColumn<>();
	public TableColumn<Project, String> ProjectAddress=new TableColumn<>();
	public TableColumn<Project, String> startDate=new TableColumn<>();
	public TableColumn<Project, String> endDate=new TableColumn<>();
	public TableColumn<Project, String> projectDescription=new TableColumn<>();
	public TableColumn<Project, Integer> implementationPhase=new TableColumn<>();
	public TableColumn<Project, Integer> projectManager=new TableColumn<>();
	public TableColumn<Project, Integer> numberOfEngineers=new TableColumn<>();
	public TableColumn<Project, Integer> investmentAmount=new TableColumn<>();
	public CategoryAxis xAxis=new CategoryAxis();
	public NumberAxis yAxis=new NumberAxis();
	public BarChart barChart=new BarChart(xAxis, yAxis);
	
	public void Switch(ActionEvent event) throws IOException {
		Stage primaryStage=new Stage();
		
		HBox root = (HBox)FXMLLoader.load(getClass().getResource("AddProjectForm.fxml"));
		
		Scene scene = new Scene(root,900,700);
		
		scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
		primaryStage.setScene(scene);
		primaryStage.show();
	}
	public void GoBackFromMEng(ActionEvent event) throws IOException {
		Stage primaryStage=new Stage();
		
		GridPane root = (GridPane)FXMLLoader.load(getClass().getResource("LoginScreen.fxml"));
		
		Scene scene = new Scene(root,800,600);
		
		scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
		primaryStage.setScene(scene);
		primaryStage.show();
	}
	
public void Switch2(ActionEvent event) throws IOException {
		
	Parent root =FXMLLoader.load(getClass().getResource("AddProjectForm.fxml"));
	stage=(Stage)((Node)event.getSource()).getScene().getWindow();
scene =new Scene(root);
stage.setScene(scene);
stage.show();
		
	}
public void GoToEngMenu(ActionEvent event) throws IOException {
	
	Parent root =FXMLLoader.load(getClass().getResource("EngineerMenu.fxml"));
	stage=(Stage)((Node)event.getSource()).getScene().getWindow();
scene =new Scene(root);
stage.setScene(scene);
stage.show();
		
	}
public void SwitchBac(ActionEvent event) throws IOException {
	
	Parent root =FXMLLoader.load(getClass().getResource("EmployeeTree.fxml"));
	stage=(Stage)((Node)event.getSource()).getScene().getWindow();
scene =new Scene(root);
stage.setScene(scene);
stage.show();
		
	}
public void SwitchToUpdate(ActionEvent event) throws IOException {
	Stage primaryStage=new Stage();
	HBox root =(HBox)FXMLLoader.load(getClass().getResource("UpdateProjectSearch.fxml"));
	Scene scene = new Scene(root,600,500);
	
	scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
	primaryStage.setScene(scene);
	primaryStage.show();
		
	}
public void ShowScene(ActionEvent event) throws IOException {
	Stage primaryStage=new Stage();
	AnchorPane root =(AnchorPane)FXMLLoader.load(getClass().getResource("ProjectsInProgressTable.fxml"));
	Scene scene = new Scene(root,1500,600);
	
	scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
	primaryStage.setScene(scene);
	primaryStage.show();
		
	}
public void Search(ActionEvent event) throws IOException {
	Stage primaryStage=new Stage();
	HBox root =(HBox)FXMLLoader.load(getClass().getResource("SearchProjectForm.fxml"));
	Scene scene = new Scene(root,900,700);
	
	scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
	primaryStage.setScene(scene);
	primaryStage.show();
		
	}
public void Showtable2(ActionEvent event) throws IOException {
	Stage primaryStage=new Stage();
	AnchorPane root =(AnchorPane)FXMLLoader.load(getClass().getResource("ProjectsByYearTable.fxml"));
	Scene scene = new Scene(root,1500,600);
	
	scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
	primaryStage.setScene(scene);
	primaryStage.show();
		
	}
public void SwitchToUpdate2(ActionEvent event) throws IOException {
	Stage primaryStage=new Stage();
	
	HBox root =(HBox)FXMLLoader.load(getClass().getResource("UpdateProjectEdit.fxml"));
	
	Scene scene = new Scene(root,800,500);
	
	scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
	primaryStage.setScene(scene);
	primaryStage.show();
		
	}
public void SwitchToDelete(ActionEvent event) throws IOException {
		Stage primaryStage=new Stage();
		
		HBox root =(HBox)FXMLLoader.load(getClass().getResource("DeleteProjectForm.fxml"));
		
		Scene scene = new Scene(root,800,500);
		
		scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
		primaryStage.setScene(scene);
		primaryStage.show();
			
		}
public void UpdateFull(ActionEvent event) throws IOException {
	getEmploy();
	ShowDataEm();
	Stage primaryStage=new Stage();
	
	HBox root =(HBox)FXMLLoader.load(getClass().getResource("UpdateEmployeeEdit.fxml"));
	
	Scene scene = new Scene(root,800,500);
	
	scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
	primaryStage.setScene(scene);
	primaryStage.show();
		
	}

private void loadData() {
	try {
		
		Connection connection = dbConn.connectDB();
		Statement statement = connection.createStatement();
		ResultSet resultSet = statement.executeQuery("SELECT * FROM Eng");
		while (resultSet.next()) {
			int id = resultSet.getInt("engid");
			String fullname = resultSet.getString("fullname");
			String gender = resultSet.getString("gender");
			String dateOfBirth = resultSet.getString("DateOFBirth");
			String email = resultSet.getString("email");
			
		}
		resultSet.close();
		statement.close();
		connection.close();
	} catch (SQLException | ClassNotFoundException e) {
		e.printStackTrace();
	}
}
public void addPro() {
    dbConn = DBConn.getDefault();
    ResultSet generatedKeys = null;
    try {
        Connection connection = dbConn.connectDB();
        
        // Insert into Project table
        PreparedStatement statement = connection.prepareStatement(
            "INSERT INTO Project (name, governorate, address, startDate, endDate, projectDescription, implementationPhase, EngineerID, numberOFImplementingParticipants, investmentAmount) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)",
            Statement.RETURN_GENERATED_KEYS
        );
        statement.setString(1, Name.getText());
        statement.setString(2, Gov.getText());
        statement.setString(3, Address.getText());
        statement.setString(4, StartDate.getText());
        statement.setString(5, EndDate.getText());
        statement.setString(6, proDe.getText());
        statement.setString(7, Iphase.getText());
        statement.setString(8, EngId.getText());
        statement.setString(9, NOP.getText());
        statement.setString(10, IAmount.getText());
        statement.executeUpdate();

        // Retrieve generated prjID
        generatedKeys = statement.getGeneratedKeys();
        int prjID = 0;
        if (generatedKeys.next()) {
            prjID = generatedKeys.getInt(1);
        }

        // Insert into Transaction table
        PreparedStatement statement2 = connection.prepareStatement(
            "INSERT INTO Transaction (TransDate, Amount, prjID) VALUES (?, ?, ?)",
            Statement.RETURN_GENERATED_KEYS
        );
        statement2.setString(1, Tdate.getText());
        statement2.setString(2, T.getText());
        statement2.setInt(3, prjID);
        statement2.executeUpdate();
        
        // Retrieve generated TransID
        generatedKeys = statement2.getGeneratedKeys();
        int transID = 0;
        if (generatedKeys.next()) {
            transID = generatedKeys.getInt(1);
        }

        int investmentAmount = Integer.parseInt(IAmount.getText());
        int transactionAmount = Integer.parseInt(T.getText());
        int difference = transactionAmount - investmentAmount;

        if (difference >= 0) {
            // Insert into Incom table
            PreparedStatement statement3 = connection.prepareStatement(
                "INSERT INTO Incom (IncomID, Amount, IncomDate, TransID) VALUES (?, ?, ?, ?)"
            );
            statement3.setInt(1, transID);  // Assuming IncomID is same as transID
            statement3.setInt(2, difference);
            statement3.setString(3, Tdate.getText());
            statement3.setInt(4, transID);
            statement3.executeUpdate();
            statement3.close();
        } else {
            // Insert into Expenss table
            PreparedStatement statement4 = connection.prepareStatement(
                "INSERT INTO Expenss (ExpenseID, Amount, ExpenseDate, TransID) VALUES (?, ?, ?, ?)"
            );
            statement4.setInt(1, transID);  // Assuming ExpenseID is same as transID
            statement4.setInt(2, Math.abs(difference));
            statement4.setString(3, Tdate.getText());
            statement4.setInt(4, transID);
            statement4.executeUpdate();
            statement4.close();
        }

        statement.close();
        statement2.close();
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

public void UpdatePro() {
	
	  if (selectedProject != null) {
		 
	        try {
	        	
	            DBConn dbConn = DBConn.getDefault();
	            Connection connection = dbConn.connectDB();
	            PreparedStatement statement = connection.prepareStatement(
	                    "UPDATE Project SET prjID = ?, name = ?, governorate = ?, address = ? ,startDate = ?,endDate = ?,projectDescription = ?,implementationPhase = ?,EngineerID = ?,numberOFImplementingParticipants = ?,investmentAmount = ? WHERE prjID = ?");
	            
	            statement.setString(1, IDU.getText());
	    		statement.setString(2, NameU.getText());
	    		statement.setString(3, GovU.getText());
	    		statement.setString(4, AddressU.getText());
	    		statement.setString(5, StartDateU.getText());
	    		statement.setString(6, EndDateU.getText());
	    		statement.setString(7, proDeU.getText());
	    		statement.setString(8, IphaseU.getText());
	    		statement.setString(9, EngIdU.getText());
	    		statement.setString(10, NOPU.getText());
	    		statement.setString(11, IAmountU.getText());
	    		statement.setInt(12,Integer.valueOf(selectedProject.prjID) );
	    		statement.executeUpdate();
	    		statement.close();
	    		connection.close();
	           
	            
	           
	           
	        } catch (SQLException | ClassNotFoundException e) {
	            e.printStackTrace();
	        }
	    }
}
public void updateEmployee() {
    if (SelectedEmployee != null) {
        try {
            DBConn dbConn = DBConn.getDefault();
            Connection connection = dbConn.connectDB();

            // Check if managerID exists
            PreparedStatement checkManagerStmt = connection.prepareStatement(
                    "SELECT COUNT(*) FROM Employee WHERE EmployeeID = ?");
            checkManagerStmt.setInt(1, Integer.parseInt(managerId.getText()));
            ResultSet rs = checkManagerStmt.executeQuery();
            rs.next();
            int managerCount = rs.getInt(1);
            rs.close();
            checkManagerStmt.close();

            if (managerCount == 0) {
                // managerID does not exist
                System.out.println("Error: managerID does not exist.");
                return;
            }

            // Proceed with the update if managerID exists
            PreparedStatement statement = connection.prepareStatement(
                    "UPDATE Employee SET EmployeeID = ?, fullname = ?, managerId = ?, gender = ?, maritalStatus = ?, cityOrVillage = ?, street = ?, email = ? WHERE EmployeeID = ?");

            statement.setInt(1, Integer.parseInt(IDEmployee.getText()));
            statement.setString(2, NameEmployee.getText());
            statement.setInt(3, Integer.parseInt(managerId.getText()));
            statement.setString(4, gender.getText());
            statement.setString(5, maritalStatus.getText());
            statement.setString(6, cityOrVillage.getText());
            statement.setString(7, street.getText());
            statement.setString(8, email.getText());
            statement.setInt(9, SelectedEmployee.getId());

            statement.executeUpdate();
            statement.close();
            connection.close();

        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
public void GetPro() {
	
String query = "SELECT * FROM Project WHERE prjID = ?";
dbConn = DBConn.getDefault();

try {  
        Connection connection = dbConn.connectDB();
     PreparedStatement pstmt = connection.prepareStatement(query) ;

    pstmt.setInt(1,Integer.valueOf(IDP.getText()) );

    try (ResultSet rs = pstmt.executeQuery()) {
        if (rs.next()) {
            selectedProject = new Project(
                    rs.getInt("prjID"),
                    rs.getString("name"),
                    rs.getString("governorate"),
                    rs.getString("address"),
                    rs.getDate("startDate"),
                    rs.getDate("endDate"),
                    rs.getString("projectDescription"),
                    rs.getInt("implementationPhase"),
                    rs.getInt("EngineerID"),
                    rs.getInt("numberOFImplementingParticipants"),
                    rs.getInt("investmentAmount")
            );
        }
        		connection.close();
    }
   
   // System.out.println(selectedProject.toString());
} catch (SQLException | ClassNotFoundException e) {
    e.printStackTrace();
}}
public void getEmploy() {
    String query = "SELECT * FROM Employee WHERE EmployeeID = ?";
    DBConn dbConn = DBConn.getDefault();
   

    try (Connection connection = dbConn.connectDB();
         PreparedStatement pstmt = connection.prepareStatement(query)) {

        pstmt.setInt(1, Integer.parseInt(IDEmployee.getText()));

        try (ResultSet rs = pstmt.executeQuery()) {
            if (rs.next()) {
                SelectedEmployee = new Employee(
                        rs.getInt("EmployeeID"),
                        rs.getString("fullName"),
                        rs.getInt("managerId"),
                        rs.getString("gender"),
                        rs.getString("maritalStatus"),
                        rs.getString("cityOrVillage"),
                        rs.getString("street"),
                        rs.getString("email")
                        
                        
                );
            }
        
        }
        
    } catch (SQLException | ClassNotFoundException e) {
        e.printStackTrace();
    }

    // Now you can use selectedEmployee as needed
    // System.out.println(selectedEmployee.toString());
}
public void GetPro2() {
	 textArea.clear();
String query = "SELECT * FROM Project WHERE prjID = ?";
dbConn = DBConn.getDefault();

try {  
        Connection connection = dbConn.connectDB();
     PreparedStatement pstmt = connection.prepareStatement(query) ;

    pstmt.setInt(1,Integer.valueOf(Search.getText()) );

    try (ResultSet rs = pstmt.executeQuery()) {
        if (rs.next()) {
            selectedProject = new Project(
                    rs.getInt("prjID"),
                    rs.getString("name"),
                    rs.getString("governorate"),
                    rs.getString("address"),
                    rs.getDate("startDate"),
                    rs.getDate("endDate"),
                    rs.getString("projectDescription"),
                    rs.getInt("implementationPhase"),
                    rs.getInt("EngineerID"),
                    rs.getInt("numberOFImplementingParticipants"),
                    rs.getInt("investmentAmount")
            );
        }
        		connection.close();
    }
   
   textArea.appendText(selectedProject.toString());
   // System.out.println(selectedProject.toString());
} catch (SQLException | ClassNotFoundException e) {
    e.printStackTrace();
}


}public void AddTocomboBox() {
	ObservableList<String> list=FXCollections.observableArrayList("Project ID","Project Name","Project governorate","Project address","start Date","End Date","Project Description","Implemention Phase","EndineerID","number OF Implementing Participants","Investment Amount");
	combo.setItems(list);
		  	
		  
}
public void ShowData() {
	 if (selectedProject != null) {
		  IDU.setText(String.valueOf(selectedProject.prjID));
		  NameU.setText(selectedProject.name);
		  GovU.setText(selectedProject.governorate);
		  AddressU.setText(selectedProject.address);
		  StartDateU.setText(String.valueOf(selectedProject.startDate));
		  EndDateU.setText(String.valueOf(selectedProject.endDate));
		  proDeU.setText(selectedProject.projectDescription);
		  IphaseU.setText(String.valueOf(selectedProject.implementationPhase));
		  EngIdU.setText(String.valueOf(selectedProject.EngineerID));
		  NOPU.setText(String.valueOf(selectedProject.numberOFImplementingParticipants));
		  IAmountU.setText(String.valueOf(selectedProject.investmentAmount));}
}
public void ShowDataEm() {
	 if (SelectedEmployee != null) {
		 IDEmployee.setText(String.valueOf(SelectedEmployee.getId()));
		
		 NameEmployee.setText(SelectedEmployee.getName());
		managerId.setText(String.valueOf(SelectedEmployee.getManagerId()));
		gender.setText(SelectedEmployee.getGender());
		maritalStatus.setText(SelectedEmployee.getMaritalStatus());
		cityOrVillage.setText(SelectedEmployee.getCity());
		street.setText(SelectedEmployee.getStreet());
		email.setText(SelectedEmployee.getEmail());
	 }}
public void DeletePro() {
    try {
        DBConn dbConn = DBConn.getDefault();
        Connection connection = dbConn.connectDB();

        // Start a transaction
        connection.setAutoCommit(false);

        int prjID = Integer.parseInt(DeleteP.getText());

        // Delete from engworksonproj table first
        PreparedStatement deleteEngworksStmt = connection.prepareStatement(
            "DELETE FROM engworksonproj WHERE prjID = ?"
        );
        deleteEngworksStmt.setInt(1, prjID);
        deleteEngworksStmt.executeUpdate();
        deleteEngworksStmt.close();

        // Delete from Incom and Expenss tables
        PreparedStatement deleteIncomeStmt = connection.prepareStatement(
            "DELETE FROM Incom WHERE TransID IN (SELECT TransID FROM Transaction WHERE prjID = ?)"
        );
        deleteIncomeStmt.setInt(1, prjID);
        deleteIncomeStmt.executeUpdate();
        deleteIncomeStmt.close();

        PreparedStatement deleteExpenseStmt = connection.prepareStatement(
            "DELETE FROM Expenss WHERE TransID IN (SELECT TransID FROM Transaction WHERE prjID = ?)"
        );
        deleteExpenseStmt.setInt(1, prjID);
        deleteExpenseStmt.executeUpdate();
        deleteExpenseStmt.close();

        // Delete from Transaction table
        PreparedStatement deleteTransactionStmt = connection.prepareStatement(
            "DELETE FROM Transaction WHERE prjID = ?"
        );
        deleteTransactionStmt.setInt(1, prjID);
        deleteTransactionStmt.executeUpdate();
        deleteTransactionStmt.close();

        // Delete from Project table
        PreparedStatement deleteProjectStmt = connection.prepareStatement(
            "DELETE FROM Project WHERE prjID = ?"
        );
        deleteProjectStmt.setInt(1, prjID);
        int affectedRows = deleteProjectStmt.executeUpdate();
        deleteProjectStmt.close();

        // Commit transaction
        connection.commit();

        if (affectedRows > 0) {
            System.out.println("Project deleted successfully.");
        } else {
            System.out.println("No project found with the given ID.");
        }

        connection.close();
    } catch (SQLException | ClassNotFoundException e) {
        e.printStackTrace();
        
    }
}

public void LoadChart() {
    List<Double> incomeData;
    List<Double> expenseData;
    List<Integer> years;

    try {
        incomeData = GetD();
        expenseData = GetE();
        years = GetY(); 
    } catch (Exception e) {
        e.printStackTrace();
        return;
    }

    // Clear existing data from the chart
    barChart.getData().clear();

    // Defining the series
    XYChart.Series<String, Number> incomeSeries = new XYChart.Series<>();
    incomeSeries.setName("Income");

    XYChart.Series<String, Number> expenseSeries = new XYChart.Series<>();
    expenseSeries.setName("Expense");

    xAxis.setLabel("Year");
    yAxis.setLabel("Amount");

    // Adding data to series
    for (int i = 0; i < years.size(); i++) {
        String year = String.valueOf(years.get(i));
        incomeSeries.getData().add(new XYChart.Data<>(year, incomeData.get(i)));
        expenseSeries.getData().add(new XYChart.Data<>(year, expenseData.get(i)));
    }

    // Adding series to the bar chart
    barChart.getData().addAll(incomeSeries, expenseSeries);
}

public List<Double> GetD() throws SQLException, ClassNotFoundException {
    List<Double> incomeData = new ArrayList<>();
    DBConn dbConn = DBConn.getDefault();
    Connection connection = dbConn.connectDB();

    String query = "SELECT YEAR(t.TransDate) AS Year, SUM(i.amount) AS TotalIncome FROM Incom i " +
                   "JOIN Transaction t ON i.TransID = t.TransID GROUP BY YEAR(t.TransDate)";
    Statement statement = connection.createStatement();
    ResultSet resultSet = statement.executeQuery(query);

    while (resultSet.next()) {
        incomeData.add(resultSet.getDouble("TotalIncome"));
    }

    resultSet.close();
    statement.close();
    connection.close();

    return incomeData;
}

public List<Double> GetE() throws SQLException, ClassNotFoundException {
    List<Double> expenseData = new ArrayList<>();
    DBConn dbConn = DBConn.getDefault();
    Connection connection = dbConn.connectDB();

    String query = "SELECT YEAR(t.TransDate) AS Year, SUM(e.amount) AS TotalExpense FROM Expenss e " +
                   "JOIN Transaction t ON e.TransID = t.TransID GROUP BY YEAR(t.TransDate)";
    Statement statement = connection.createStatement();
    ResultSet resultSet = statement.executeQuery(query);

    while (resultSet.next()) {
        expenseData.add(resultSet.getDouble("TotalExpense"));
    }

    resultSet.close();
    statement.close();
    connection.close();

    return expenseData;
}
public List<Integer> GetY() throws SQLException, ClassNotFoundException {
    List<Integer> years = new ArrayList<>();
    DBConn dbConn = DBConn.getDefault();
    Connection connection = dbConn.connectDB();

    String query = "SELECT DISTINCT YEAR(t.TransDate) AS Year FROM Transaction t ORDER BY Year";
    Statement statement = connection.createStatement();
    ResultSet resultSet = statement.executeQuery(query);

    while (resultSet.next()) {
        years.add(resultSet.getInt("Year"));
    }

    resultSet.close();
    statement.close();
    connection.close();

    return years;
}
public void ShowTab() {
	DBConn dbConn = DBConn.getDefault();
	try {
		tableView.getItems().clear();
		

		Connection connection = dbConn.connectDB();
		Statement statement = connection.createStatement();
		ResultSet resultSet = statement.executeQuery("SELECT p.prjID AS ProjectID,COALESCE (SUM(i.amount), 0) AS TotalIncome, COALESCE (SUM(e.amount), 0) AS TotalExpense,p.name AS projectNmae , p.governorate as projectGovernorate, p.address as ProjectAddress , p.startDate , p.endDate, p.projectDescription, p.implementationPhase, p.EngineerID as projectManager , p.numberOFImplementingParticipants as numberOfEngineers, p.investmentAmount FROM Project p LEFT JOIN Transaction t ON p.prjID = t.prjID LEFT JOIN Incom i ON t.TransID = i.TransID LEFT JOIN Expenss e ON t.TransID = e.TransID WHERE YEAR(p.endDate) >localtime() GROUP BY p.prjID ORDER BY p.prjID");
pid.setCellValueFactory(j->new SimpleIntegerProperty((j.getValue().prjID)).asObject()
				
				);income.setCellValueFactory(j->new SimpleIntegerProperty((j.getValue().totalIncome)).asObject());
				Expense.setCellValueFactory(j->new SimpleIntegerProperty((j.getValue().totalExpense)).asObject());
				namep.setCellValueFactory(j->new SimpleStringProperty((j.getValue().name)));
				projectGovernorate.setCellValueFactory(j->new SimpleStringProperty((j.getValue().governorate)));
				ProjectAddress.setCellValueFactory(j->new SimpleStringProperty((j.getValue().address)));
				startDate.setCellValueFactory(j->new SimpleStringProperty((String.valueOf(j.getValue().startDate))));
				endDate.setCellValueFactory(j->new SimpleStringProperty((String.valueOf(j.getValue().endDate))));
				projectDescription.setCellValueFactory(j->new SimpleStringProperty((j.getValue().projectDescription)));
				implementationPhase.setCellValueFactory(j->new SimpleIntegerProperty((j.getValue().implementationPhase)).asObject());		
				numberOfEngineers.setCellValueFactory(j->new SimpleIntegerProperty((j.getValue().numberOfEngineers)).asObject());
				investmentAmount.setCellValueFactory(j->new SimpleIntegerProperty((j.getValue().investmentAmount)).asObject());
				// tableView.getColumns().addAll(pid, income, Expense, namep,projectGovernorate,ProjectAddress,startDate,endDate,projectDescription,implementationPhase,numberOfEngineers,investmentAmount);
				while (resultSet.next()) {
				
			int id = resultSet.getInt("ProjectID");
			int income = resultSet.getInt("TotalIncome");
			int expense = resultSet.getInt("TotalExpense");
			String add = resultSet.getString("projectNmae");
			String st = resultSet.getString("projectGovernorate");
			String end = resultSet.getString("ProjectAddress");
			Date ProjectD = resultSet.getDate("startDate");
			Date num = resultSet.getDate("endDate");
			String i = resultSet.getString("projectDescription");
			
			int part = resultSet.getInt("implementationPhase"); 
			int Amount = resultSet.getInt("projectManager");
			int en = resultSet.getInt("numberOfEngineers");
			int cv = resultSet.getInt("investmentAmount");
			tableView.getItems().add(new Project(id, income, expense, add, st,
            
					end, ProjectD, num, i,
             part, Amount, en, cv));
		}

						
						
		resultSet.close();
		statement.close();
		connection.close();
	} catch (SQLException | ClassNotFoundException e) {
		e.printStackTrace();
	}
}
public void ShowTab2() {
    DBConn dbConn = DBConn.getDefault();
    try {
        tableView.getItems().clear();

        Connection connection = dbConn.connectDB();
        String query = "SELECT p.prjID AS ProjectID, COALESCE(SUM(i.amount), 0) AS TotalIncome, " +
                       "COALESCE(SUM(e.amount), 0) AS TotalExpense, p.name AS projectName, " +
                       "p.governorate AS projectGovernorate, p.address AS ProjectAddress, " +
                       "p.startDate, p.endDate, p.projectDescription, p.implementationPhase, " +
                       "p.EngineerID AS projectManager, p.numberOFImplementingParticipants AS numberOfEngineers, " +
                       "p.investmentAmount " +
                       "FROM Project p " +
                       "LEFT JOIN Transaction t ON p.prjID = t.prjID " +
                       "LEFT JOIN Incom i ON t.TransID = i.TransID " +
                       "LEFT JOIN Expenss e ON t.TransID = e.TransID " +
                       "WHERE YEAR(p.endDate) = ? " +
                       "GROUP BY p.prjID " +
                       "ORDER BY p.prjID";

        PreparedStatement statement = connection.prepareStatement(query);
        statement.setInt(1, Integer.parseInt(Sap.getText()));
        ResultSet resultSet = statement.executeQuery();

        // Set up table columns
        pid.setCellValueFactory(j -> new SimpleIntegerProperty(j.getValue().getPrjID()).asObject());
        income.setCellValueFactory(j -> new SimpleIntegerProperty(j.getValue().totalIncome).asObject());
        Expense.setCellValueFactory(j -> new SimpleIntegerProperty(j.getValue().totalExpense).asObject());
        namep.setCellValueFactory(j -> new SimpleStringProperty(j.getValue().getName()));
        projectGovernorate.setCellValueFactory(j -> new SimpleStringProperty(j.getValue().getGovernorate()));
        ProjectAddress.setCellValueFactory(j -> new SimpleStringProperty(j.getValue().getAddress()));
        startDate.setCellValueFactory(j -> new SimpleStringProperty(String.valueOf(j.getValue().getStartDate())));
        endDate.setCellValueFactory(j -> new SimpleStringProperty(String.valueOf(j.getValue().getEndDate())));
        projectDescription.setCellValueFactory(j -> new SimpleStringProperty(j.getValue().getProjectDescription()));
        implementationPhase.setCellValueFactory(j -> new SimpleIntegerProperty(j.getValue().getImplementationPhase()).asObject());
        numberOfEngineers.setCellValueFactory(j -> new SimpleIntegerProperty(j.getValue().numberOfEngineers).asObject());
        investmentAmount.setCellValueFactory(j -> new SimpleIntegerProperty(j.getValue().getInvestmentAmount()).asObject());

        while (resultSet.next()) {
            int id = resultSet.getInt("ProjectID");
            int totalIncome = resultSet.getInt("TotalIncome");
            int totalExpense = resultSet.getInt("TotalExpense");
            String projectName = resultSet.getString("projectName");
            String projectGovernorate = resultSet.getString("projectGovernorate");
            String projectAddress = resultSet.getString("ProjectAddress");
            Date startDate = resultSet.getDate("startDate");
            Date endDate = resultSet.getDate("endDate");
            String projectDescription = resultSet.getString("projectDescription");
            int implementationPhase = resultSet.getInt("implementationPhase");
            int projectManager = resultSet.getInt("projectManager");
            int numberOfEngineers = resultSet.getInt("numberOfEngineers");
            int investmentAmount = resultSet.getInt("investmentAmount");

            tableView.getItems().add(new Project(id, totalIncome, totalExpense, projectName, projectGovernorate, 
                                                 projectAddress, startDate, endDate, projectDescription, 
                                                 implementationPhase, projectManager, numberOfEngineers, 
                                                 investmentAmount));
        }

        // Load chart with data
        LoadChart();

        resultSet.close();
        statement.close();
        connection.close();
    } catch (SQLException | ClassNotFoundException e) {
        e.printStackTrace();
    }
}
public void FngScene(ActionEvent event) throws IOException {
	Stage primaryStage=new Stage();
	
	HBox root = (HBox)FXMLLoader.load(getClass().getResource("AddEngineerForm.fxml"));
	
	Scene scene = new Scene(root,800,600);
	
	scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
	primaryStage.setScene(scene);
	primaryStage.show();
}
public void SwitTOSeEng(ActionEvent event) throws IOException {
	Stage primaryStage=new Stage();
	
	HBox root = (HBox)FXMLLoader.load(getClass().getResource("SearchEngineerForm.fxml"));
	
	Scene scene = new Scene(root,800,600);
	
	scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
	primaryStage.setScene(scene);
	primaryStage.show();
}
public void SwitchToDeEng(ActionEvent event) throws IOException {
	Stage primaryStage=new Stage();
	
	HBox root = (HBox)FXMLLoader.load(getClass().getResource("DeleteEngineerForm.fxml"));
	
	Scene scene = new Scene(root,800,600);
	
	scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
	primaryStage.setScene(scene);
	primaryStage.show();
}
}
