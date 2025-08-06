import java.sql.*;
import java.lang.*;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

class MysqlConProp {
	   // JDBC driver name and database URL
		static String JDBC_DRIVER = null;
	    static String DB_URL = null;
	    static String USER = null;
	    static String PASS = null;
    
	   public static void main(String[] args) {
		   try (InputStream input = new FileInputStream("C:\\Users\\u0123975\\eclipse-workspace\\Postman\\src\\dbConfig.properties")) {

	            Properties prop = new Properties();

	            // load a properties file
	            prop.load(input);
	            
	            JDBC_DRIVER = prop.getProperty("JDBC_DRIVER");
	            DB_URL = prop.getProperty("DB_URL");
	            USER = prop.getProperty("USER");
	            PASS = prop.getProperty("PASS");
	            
	            // get the property value and print it out
	            System.out.println(JDBC_DRIVER);
	            System.out.println(DB_URL);
	            System.out.println(USER);
	            System.out.println(PASS);
	            
	        } catch (IOException ex) {
	            ex.printStackTrace();
	        }
	 /* Connection conn = null;
	  Statement stmt = null;
	   try{
	      //STEP 2: Register JDBC driver
	      Class.forName(JDBC_DRIVER);

	      //STEP 3: Open a connection
	      System.out.println("Connecting to database...");
	      conn = DriverManager.getConnection(DB_URL, USER, PASS);

	      //STEP 4: Execute a query
	      System.out.println("Creating database...");
	      stmt = conn.createStatement();
	      
	      String sql = "CREATE DATABASE STUDENTS";
	      stmt.executeUpdate(sql);
	      System.out.println("Database created successfully...");
	   }catch(SQLException se){
	      //Handle errors for JDBC
	      se.printStackTrace();
	   }catch(Exception e){
	      //Handle errors for Class.forName
	      e.printStackTrace();
	   }finally{
	      //finally block used to close resources
	      try{
	         if(stmt!=null)
	            stmt.close();
	      }catch(SQLException se2){
	      }// nothing we can do
	      try{
	         if(conn!=null)
	            conn.close();
	      }catch(SQLException se){
	         se.printStackTrace();
	      }//end finally try
	   }//end try
	   System.out.println("Goodbye!");*/
	}//end main
}//end JDBCExample
