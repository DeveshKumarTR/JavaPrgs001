package bean;

import java.sql.*;
//import static bean.Provider.*;

public class ConnectionProvider{
	//MySQL Connection
	static String DRIVER="com.mysql.jdbc.Driver";
	static String CONNECTION_URL="jdbc:mysql://localhost:3306/student";
	static String USERNAME="root";
	static String PASSWORD="root123";
	
	static Connection con = null;
	static {
		try {
			Class.forName(DRIVER);
			con = DriverManager.getConnection(CONNECTION_URL, USERNAME, PASSWORD);
		} catch (Exception e) {
		}
	}

	public static Connection getCon() {
		return con;
	}
}
