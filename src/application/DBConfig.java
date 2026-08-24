package application;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;


public class DBConfig {

	private static Properties props;

	private static Properties getProps() {
		if (props == null) {
			props = new Properties();
			try (FileInputStream fis = new FileInputStream("db.properties")) {
				props.load(fis);
			} catch (IOException e) {
				throw new RuntimeException(
						"error", e);
			}
		}
		return props;
	}

	public static String getHost() {
		return getProps().getProperty("db.host");
	}

	public static String getPort() {
		return getProps().getProperty("db.port");
	}

	public static String getName() {
		return getProps().getProperty("db.name");
	}

	public static String getUser() {
		return getProps().getProperty("db.user");
	}

	public static String getPassword() {
		return getProps().getProperty("db.password");
	}

	public static String getJdbcUrl() {
		return "jdbc:mysql://" + getHost() + ":" + getPort() + "/" + getName();
	}
}
