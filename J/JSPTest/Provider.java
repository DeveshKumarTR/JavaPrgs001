package bean;

public interface Provider {
/*
Oracle connection*/
/*String DRIVER="oracle.jdbc.driver.OracleDriver";
String CONNECTION_URL="jdbc:oracle:thin:@localhost:1521:xe";
String USERNAME="system";
String PASSWORD="oracle";
*/

//MySQL Connection
String DRIVER="com.mysql.jdbc.Driver";
String CONNECTION_URL="jdbc:mysql://localhost:3306/student";
String USERNAME="root";
String PASSWORD="root123";
}
