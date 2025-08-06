package bean;

import java.sql.*;
import static bean.Provider.*;
import java.io.*;

public class RegisterDao {

	public static int register(User u) {
		int status = 0;
		try {
			Connection con = ConnectionProvider.getCon();
			PreparedStatement ps = con.prepareStatement("insert into user432 values(?,?,?)");
			ps.setString(1, u.getUname());
			ps.setString(2, u.getUemail());
			ps.setString(3, u.getUpass());

			status = ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}

		return status;
	}
}

class User {
	private String uname, upass, uemail;

	public String getUname() {
		return uname;
	}

	public void setUname(String uname) {
		this.uname = uname;
	}

	public String getUpass() {
		return upass;
	}

	public void setUpass(String upass) {
		this.upass = upass;
	}

	public String getUemail() {
		return uemail;
	}

	public void setUemail(String uemail) {
		this.uemail = uemail;
	}

}

class ConnectionProvider {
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

	// MySQL Connection
	static String DRIVER = "com.mysql.jdbc.Driver";
	static String CONNECTION_URL = "jdbc:mysql://localhost:3306/student";
	static String USERNAME = "root";
	static String PASSWORD = "root123";
}
