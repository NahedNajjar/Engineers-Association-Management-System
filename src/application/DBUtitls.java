package application;

import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TreeItem;
import javafx.scene.control.TreeView;
import javafx.stage.Stage;

//In your JavaFX application, write SQL queries for sign-up and login
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.stage.Stage;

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
public class DBUtitls {
	public static void changeScene(ActionEvent event, String fxmlFile, String title, String username) {

		Parent root = null;

		if (username != null) {
			try {
				FXMLLoader loader = new FXMLLoader(DBUtitls.class.getResource(fxmlFile));
				root = loader.load();
				LoggedInController loggedInController = loader.getController();
				loggedInController.setUserInformation(username);
				loggedInController.loadChartData();
			} catch (IOException e) {
				e.printStackTrace();
			}

		} else {
			try {
				root = FXMLLoader.load(DBUtitls.class.getResource(fxmlFile));

			} catch (IOException e) {
				e.printStackTrace();
			}
		}

		
		Stage stage;
        if (event.getSource() instanceof Node) {
            stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        } else if (event.getSource() instanceof MenuItem) {
            stage = (Stage) ((MenuItem) event.getSource()).getParentPopup().getOwnerWindow();
        } else {
            throw new IllegalArgumentException("Unsupported event source");
        }
		stage.setTitle(title);
		stage.setScene(new Scene(root, 800, 600));
		stage.show();
	}
	public static void changeScene3(ActionEvent event, String fxmlFile, String title, String username) {
	    Parent root = null;

	    if (username != null) {
	        try {
	            FXMLLoader loader = new FXMLLoader(DBUtitls.class.getResource(fxmlFile));
	            root = loader.load();
	            LoggedInController loggedInController = loader.getController();

	        } catch (IOException e) {
	            e.printStackTrace();
	        }

	    } else {
	        try {
	            root = FXMLLoader.load(DBUtitls.class.getResource(fxmlFile));

	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	    }

	    Node sourceNode = ((MenuItem) event.getSource()).getParentPopup().getOwnerNode();
	    Stage stage = (Stage) sourceNode.getScene().getWindow();
	    stage.setTitle(title);
	    stage.setScene(new Scene(root, 800, 600));
	    stage.show();
	}
	public static void changeScene4(ActionEvent event, String fxmlFile, String title, String username) {
	    Parent root = null;

	    if (username != null) {
	        try {
	            FXMLLoader loader = new FXMLLoader(DBUtitls.class.getResource(fxmlFile));
	            root = loader.load();
	            LoggedInController loggedInController = loader.getController();

	        } catch (IOException e) {
	            e.printStackTrace();
	        }

	    } else {
	        try {
	            root = FXMLLoader.load(DBUtitls.class.getResource(fxmlFile));

	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	    }

	    Node sourceNode = ((MenuItem) event.getSource()).getParentPopup().getOwnerNode();
	    Stage stage = (Stage) sourceNode.getScene().getWindow();
	    stage.setTitle(title);
	    stage.setScene(new Scene(root, 800, 600));
	    stage.show();
	}

    public static void changeScene2(ActionEvent event, String fxmlFile, String title, String username) throws Exception {
        Parent root = null;

        try {
            FXMLLoader loader = new FXMLLoader(DBUtitls.class.getResource(fxmlFile));
            root = loader.load();
            EmployeeController empController = loader.getController();

            DBConn dbHandler =DBConn.getDefault();
            TreeItem<String> rootItem = new TreeItem<>("Employees");

            Map<Integer, List<Employee>> hierarchy = dbHandler.getEmployeesHierarchy();
            empController.buildTree(rootItem, hierarchy, 0);

            empController.treeView.setRoot(rootItem);

        } catch (IOException  e) {
            e.printStackTrace();
        }

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setTitle(title);
        stage.setScene(new Scene(root, 800, 600));
        stage.show();
    }

	public static void signUpUser(ActionEvent event, String username, String password) {
		Connection connection = null;
		PreparedStatement pInsert = null;
		PreparedStatement pCheckUserExists = null;
		ResultSet resultSet = null;

		try {
			connection = DriverManager.getConnection(DBConfig.getJdbcUrl(), DBConfig.getUser(), DBConfig.getPassword());

			String checkUserQuery = "SELECT COUNT(*) FROM users WHERE username = ?";
			pCheckUserExists = connection.prepareStatement(checkUserQuery);
			pCheckUserExists.setString(1, username);
			resultSet = pCheckUserExists.executeQuery();

			if (resultSet.next() && resultSet.getInt(1) > 0) {
				Alert alert = new Alert(Alert.AlertType.ERROR);
				alert.setContentText("You cannot use this username!");
				alert.show();
			} else {
				String insertQuery = "INSERT INTO users (username, password) VALUES (?, ?)";
				pInsert = connection.prepareStatement(insertQuery);
				pInsert.setString(1, username);
				pInsert.setString(2, password);
				pInsert.executeUpdate();

				changeScene(event, "Dashboard.fxml", "Logged In", username);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			try {
				if (resultSet != null)
					resultSet.close();
				if (pCheckUserExists != null)
					pCheckUserExists.close();
				if (pInsert != null)
					pInsert.close();
				if (connection != null)
					connection.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}

	public static void logInUser(ActionEvent event, String username, String password) {

		String jdbcURL = DBConfig.getJdbcUrl();
		String username1 = DBConfig.getUser();
		String password1 = DBConfig.getPassword();

		Connection connection = null;
		PreparedStatement preparedStatement = null;

		ResultSet resultSet = null;

		try {
			connection = DriverManager.getConnection(jdbcURL, username1, password1);
			preparedStatement = connection.prepareStatement("SELECT password FROM users WHERE username = ?");
			preparedStatement.setString(1, username);
			resultSet = preparedStatement.executeQuery();

			if (!resultSet.isBeforeFirst()) {

				Alert alert = new Alert(Alert.AlertType.ERROR);
				alert.setContentText("provided credentials are incorrect!");
				alert.show();
			} else {
				while (resultSet.next()) {
					String retrievedOassword = resultSet.getString("password");
					if (retrievedOassword.equals(password)) {
						changeScene(event, "Dashboard.fxml", "Welcom", username);
					} else {
						Alert alert = new Alert(Alert.AlertType.ERROR);
						alert.setContentText("provided credentials are incorrect!");
						alert.show();
					}

				}

			}

		} catch (SQLException e) {
			e.printStackTrace();

		} finally {
			try {
				if (resultSet != null) {
					resultSet.close();
				}
			} catch (SQLException e) {
				e.printStackTrace();

			}
			try {
				if (preparedStatement != null) {
					preparedStatement.close();
				}
			} catch (SQLException e) {
				e.printStackTrace();

			}

			
		}
	}

}
