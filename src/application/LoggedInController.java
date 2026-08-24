package application;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.LineChart;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;

import java.util.List;

public class LoggedInController implements Initializable {

	@FXML
	private Label lable_welcome;
	@FXML
	private Button btn_Eng;
	@FXML
	private Button btn_Emp;
	@FXML
	private Button btn_prj;
	@FXML
	private Button btn_FS;
	@FXML
	private Button btn_logOut;

	@FXML
	private BarChart<String, Number> barChart;
	@FXML
	private CategoryAxis xAxis;
	@FXML
	private NumberAxis yAxis;


	@Override
	public void initialize(URL location, ResourceBundle resources) {

		btn_logOut.setOnAction(new EventHandler<ActionEvent>() {

			@Override
			public void handle(ActionEvent event) {
				DBUtitls.changeScene(event, "LoginScreen.fxml", "Log In", null);
			}

		});

		btn_Emp.setOnAction(new EventHandler<ActionEvent>() {

			@Override
			public void handle(ActionEvent event) {
				try {
					DBUtitls.changeScene2(event, "EmployeeTree.fxml", "EmployeeScreen", null);
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}

		});
		btn_Eng.setOnAction(t->{
			SampleController m=new SampleController();
			try {
				m.GoToEngMenu(t);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}) ;
	    loadChartData();

	}

	public void setUserInformation(String username) {
		lable_welcome.setText("Welcome " + username + "!");

	}
	public void Switche(ActionEvent event) throws IOException {
		Stage primaryStage=new Stage();
		
		BorderPane root = (BorderPane)FXMLLoader.load(getClass().getResource("ProjectMenu.fxml"));
		
		Scene scene = new Scene(root,900,700);
		
		scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
		primaryStage.setScene(scene);
		primaryStage.show();
	}

	public void loadChartData() {
		DBConn dbHandler =DBConn.getDefault();
		List<Double> incomeData;
		List<Double> expenseData;
		List<Integer> years;

		try {
			incomeData = dbHandler.getIncomeData();
			expenseData = dbHandler.getExpenseData();
			years = dbHandler.getYears(); 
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

}