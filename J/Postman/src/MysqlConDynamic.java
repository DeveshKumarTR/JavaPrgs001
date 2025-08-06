import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.sql.*;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
  
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

class MysqlConDynamic {
	    static String ID = null;
		// JDBC driver name and database URL
		static String jdbcDriver = null;
	    static String dbUri = null;
	    static String user = null;
	    static String pcode = null;
	    
	    public static void main(String[] args) throws ParserConfigurationException,
	    SAXException, IOException {

	    	  //Get Document Builder
	        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
	        DocumentBuilder builder = factory.newDocumentBuilder();

	        // Load the input XML document, parse it and return an instance of the
	        // Document class.
	        Document document = builder.parse(new File("C:\\Users\\u0123975\\eclipse-workspace\\Postman\\src\\dbConfig.xml"));
		
		    List<DbConfigInitializer> dbConfigInitializer = new ArrayList<DbConfigInitializer>();
	        NodeList nodeList = document.getDocumentElement().getChildNodes();
	        for (int i = 0; i < nodeList.getLength(); i++) {
	             Node node = nodeList.item(i);

	             if (node.getNodeType() == Node.ELEMENT_NODE) {
	                  Element elem = (Element) node;

	                  // Get the value of the ID attribute.
	                  ID = node.getAttributes().getNamedItem("ID").getNodeValue();

	                  // Get the value of all sub-elements.
	                  jdbcDriver = elem.getElementsByTagName("JDBC_DRIVER")
	                                      .item(0).getChildNodes().item(0).getNodeValue();

	                  dbUri = elem.getElementsByTagName("DB_URL").item(0)
	                                      .getChildNodes().item(0).getNodeValue();

	                  user = elem.getElementsByTagName("USER")
	                                      .item(0).getChildNodes().item(0).getNodeValue();

	                  pcode = elem.getElementsByTagName("PASS")
	                                      .item(0).getChildNodes().item(0).getNodeValue();

	                  dbConfigInitializer.add(new DbConfigInitializer(ID, jdbcDriver, dbUri, user, pcode));
	             }
	        }
	        // Print all employees.
	        for (DbConfigInitializer dbConfigIterator: dbConfigInitializer)
	             System.out.println(dbConfigIterator.toString());
	  
	  Connection conn = null;
	  Statement stmt = null;
	   try{
	      //STEP 2: Register JDBC driver
	     // Class.forName("com.mysql.jdbc.Driver");
		   Class.forName(jdbcDriver);
		   
	      //STEP 3: Open a connection
	      System.out.println("Connecting to database...");
	      //conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/", "root", "root123");
	      conn = DriverManager.getConnection(dbUri, user, pcode);
	      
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
	   System.out.println("Goodbye!");
	}//end main
}//end JDBCExample
