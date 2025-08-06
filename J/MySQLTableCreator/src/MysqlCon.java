import java.sql.*;

class MysqlCon {
	// JDBC driver name and database URL
	static final String JDBC_DRIVER = "com.mysql.cj.jdbc.Driver";
	//static final String DB_URL = "jdbc:mysql://192.168.1.16:3306/students";
	static final String DB_URL = "jdbc:mysql://localhost:3306/students";
	
	// Database credentials
	static final String USER = "root";
	static final String PASS = "root123";

	public static void main(String[] args) {

		Connection conn = null;
		Statement st = null;
		try {
			// STEP 2: Register JDBC driver
			Class.forName(JDBC_DRIVER);

			// STEP 3: Open a connection
			System.out.println("Connecting to database...");
			conn = DriverManager.getConnection(DB_URL, USER, PASS);

			// STEP 4: Execute a query
			System.out.println("Creating database...");
			st = conn.createStatement();

			//String sql = "CREATE DATABASE STUDENTS";
			//st.executeUpdate(sql);
			

			conn.setAutoCommit(false);
//Student identifier
			/*
			st.addBatch("DROP TABLE IF EXISTS student");

			st.addBatch("CREATE TABLE student(Name VARCHAR(100), STUID VARCHAR(100) PRIMARY KEY)");

			st.addBatch("INSERT INTO student(Name, STUID) " + "VALUES('Devesh', '2ndJan78')");
			st.addBatch("INSERT INTO student(Name, STUID) " + "VALUES('Shruti', '14theb80')");
			st.addBatch("INSERT INTO student(Name, STUID) " + "VALUES('Yug', '18thJan09')");
			st.addBatch("INSERT INTO student(Name, STUID) " + "VALUES('Arsh', '1stAug16')");
			 */
			
//Java Questions
			/*
			st.addBatch("DROP TABLE IF EXISTS java");

			st.addBatch("CREATE TABLE java(Question VARCHAR(100), CH1 VARCHAR(100), CH2 VARCHAR(100), CH3 VARCHAR(100), CH4 VARCHAR(100), Answer INT)");
			st.addBatch("INSERT INTO java(Question, CH1, CH2, CH3, CH4, Answer) " + "VALUES('WHAT IS COMPUTER?', 'WASHING MACHINE', 'Vacuum cleaner', 'Refrigerator', 'Computing machine', 4)");
			st.addBatch("INSERT INTO java(Question, CH1, CH2, CH3, CH4, Answer) " + "VALUES('Latest version of Java', '6', '14', '11', '8', 2)");
			st.addBatch("INSERT INTO java(Question, CH1, CH2, CH3, CH4, Answer) " + "VALUES('InstanceMethods of ThreadClass', 'a.start(),c.run()', 'b.stop()', 'c.threadstart()', 'd.sleep(long msec)', 1)");
			st.addBatch("INSERT INTO java(Question, CH1, CH2, CH3, CH4, Answer) " + "VALUES('Weight of Java compiler', '2kg', 'Null', 'Compiler does not have weight', 'Void', 3)");
			*/
			
//Fill Questions
				/*
				st.addBatch("DROP TABLE IF EXISTS fill");

				st.addBatch("CREATE TABLE fill(Question VARCHAR(100), Answer VARCHAR(100))");
				st.addBatch("INSERT INTO fill(Question, Answer) " + "VALUES('VSNL stands for?', ' Videsh Sanchar Nigam Limitede')");
				st.addBatch("INSERT INTO fill(Question, Answer) " + "VALUES('Who wrote UNIX', 'Pike')");
				st.addBatch("INSERT INTO fill(Question, Answer) " + "VALUES('FTP stands for', 'File Transfer Protocol')");
				st.addBatch("INSERT INTO fill(Question, Answer) " + "VALUES('CISC stands for', 'Complex Instruction Set Computers')");
				st.addBatch("INSERT INTO fill(Question, Answer) " + "VALUES('Who developed \"C \" language', 'DENNIS RITCHIE')");
				st.addBatch("INSERT INTO fill(Question, Answer) " + "VALUES('The acronym VLSI stands for', 'Very Large Scale Integration')");
				st.addBatch("INSERT INTO fill(Question, Answer) " + "VALUES('VIRUS stands for', 'Vital information resourse under sieze')");
				*/
				
//reEval table
				/*
				st.addBatch("DROP TABLE IF EXISTS reEval");

				st.addBatch("CREATE TABLE reEval(Name VARCHAR(100), STUID VARCHAR(100) PRIMARY KEY)");

				st.addBatch("INSERT INTO reEval(Name, STUID) " + "VALUES('Devesh', '2ndJan78')");
				st.addBatch("INSERT INTO reEval(Name, STUID) " + "VALUES('Shruti', '14theb80')");
				*/
//from JSP to table			 
				st.addBatch("DROP TABLE IF EXISTS reEval");

				st.addBatch("CREATE TABLE user432(Name VARCHAR(100), STUID VARCHAR(100) PRIMARY KEY)");

				
			int counts[] = st.executeBatch();
			System.out.printf("Committed %d updates", counts.length);
			System.out.println("step-5");
			conn.commit();
			System.out.println("step-6");
			System.out.printf("Committed %d updates", counts.length);

			

			System.out.println("Database created successfully...");
		} catch (SQLException se) {
			// Handle errors for JDBC
			se.printStackTrace();
		} catch (Exception e) {
			// Handle errors for Class.forName
			e.printStackTrace();
		} finally {
			// finally block used to close resources
			try {
				if (st != null)
					st.close();
			} catch (SQLException se2) {
			} // nothing we can do
			try {
				if (conn != null)
					conn.close();
			} catch (SQLException se) {
				se.printStackTrace();
			} // end finally try
		} // end try
		System.out.println("Goodbye!");
	}// end main
}// end JDBCExample