package application;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;

public class DBConn {
	  private Connection con;
	    private String dbURL;
	    private String dbUsername;
	    private String dbPassword;
	    private String URL;
	    private String port;
	    private String dbName;

	    DBConn(String URL, String port, String dbName, String dbUsername, String dbPassword) {


	        this.URL = URL;
	        this.port = port;
	        this.dbName = dbName;
	        this.dbUsername = dbUsername;
	        this.dbPassword = dbPassword;
	    }

	    public static DBConn getDefault() {
	        return new DBConn(DBConfig.getHost(), DBConfig.getPort(), DBConfig.getName(), DBConfig.getUser(), DBConfig.getPassword());
	    }

	    public Connection connectDB() throws ClassNotFoundException, SQLException {

	        dbURL = "jdbc:mysql://" + URL + ":" + port + "/" + dbName + "?verifyServerCertificate=false";
	        System.out.println(dbURL);

	        Properties p = new Properties();
	        p.setProperty("user", dbUsername);
	        p.setProperty("password", dbPassword);
	        p.setProperty("useSSL", "false");
	        p.setProperty("autoReconnect", "true");

	        Class.forName("com.mysql.jdbc.Driver");
	        con = DriverManager.getConnection (dbURL, p);
	        //new com.mysql.jdbc.Driver();
	        //con = DriverManager.getConnection(dbURL,p);

	        return con;
}
	    public List<Double> getIncomeData() throws Exception {
	        List																																												<Double> incomeData = new ArrayList<>();
	        Connection conn = connectDB();
	        Statement stmt = conn.createStatement();
	        String sql = "SELECT YEAR(t.TransDate) AS Year, COALESCE(SUM(i.amount), 0) AS TotalIncome FROM Transaction t LEFT JOIN Incom i ON t.TransID = i.TransID GROUP BY YEAR(t.TransDate) ORDER BY Year;";
	        ResultSet rs = stmt.executeQuery(sql);
	        while (rs.next()) {
	            incomeData.add(rs.getDouble("totalincome"));
	        }
	        return incomeData;
	    }

	    public List<Double> getExpenseData() throws Exception {
	        List<Double> expenseData = new ArrayList<>();
	        Connection conn = connectDB();
	        Statement stmt = conn.createStatement();
	        String sql = "SELECT YEAR(t.TransDate) AS Year, COALESCE(SUM(e.amount), 0) AS TotalExpense FROM Transaction t LEFT JOIN Expenss e ON t.TransID = e.TransID GROUP BY YEAR(t.TransDate) ORDER BY Year;";
	        ResultSet rs = stmt.executeQuery(sql);
	        while (rs.next()) {
	            expenseData.add(rs.getDouble("TotalExpense"));
	        }
	        return expenseData;
	    }

	    
	    public List<Integer> getYears() throws SQLException {
	        List<Integer> years = new ArrayList<>();
	        Connection connection = null;
	        PreparedStatement preparedStatement = null;
	        ResultSet resultSet = null;

	        try {
		        connection = DriverManager.getConnection(DBConfig.getJdbcUrl(), DBConfig.getUser(), DBConfig.getPassword());

	            String sql = "SELECT DISTINCT YEAR(IncomDate) AS Year FROM Incom UNION SELECT DISTINCT YEAR(ExpenseDate) AS Year FROM Expenss";
	            preparedStatement = connection.prepareStatement(sql);
	            resultSet = preparedStatement.executeQuery();

	            while (resultSet.next()) {
	                int year = resultSet.getInt("Year");
	                years.add(year);
	            }
	        } finally {
	            // Close the database resources in the finally block
	            if (resultSet != null) {
	                resultSet.close();
	            }
	            if (preparedStatement != null) {
	                preparedStatement.close();
	            }
	           
	        }

	        return years;
	    }
	    
	    public Map<Integer, List<Employee>> getEmployeesHierarchy() throws Exception {
	        Map<Integer, List<Employee>> hierarchy = new HashMap<>();
	        String sql = "SELECT EmployeeID, fullName, managerID , cityOrVillage, gender, maritalStatus, street, email   FROM Employee";
	        try (Connection conn = connectDB();
	             PreparedStatement stmt = conn.prepareStatement(sql);
	             ResultSet rs = stmt.executeQuery()) {
	            while (rs.next()) {
	                int id = rs.getInt("EmployeeID");
	                String name = rs.getString("fullName");
	                int managerId = rs.getInt("ManagerID");
	                String city = rs.getString("cityOrVillage");

	                String gender = rs.getString("gender");
	                String maritalStatus = rs.getString("maritalStatus");
	                String street = rs.getString("street");
	                String email = rs.getString("email");


	                Employee employee = new Employee(id, name, managerId,gender,maritalStatus,city,street,email);
	                hierarchy.computeIfAbsent(managerId, k -> new ArrayList<>()).add(employee);
	            }
	        }
	        return hierarchy;
	    }
	    }
