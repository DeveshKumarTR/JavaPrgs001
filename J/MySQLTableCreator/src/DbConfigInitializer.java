public class DbConfigInitializer {
 
    private String ID;
    private String JDBC_DRIVER;
    private String DB_URL;
    private String USER;
    private String PASS;
 
    public DbConfigInitializer(String ID, String JDBC_DRIVER, String DB_URL, String USER, String PASS) {
         this.ID = ID;
         this.JDBC_DRIVER = JDBC_DRIVER;
         this.DB_URL = DB_URL;
         this.USER = USER;
         this.PASS = PASS;
    }
 
    @Override
    public String toString() {
         return "<" + ID + ", " + JDBC_DRIVER + ", " + DB_URL + ", " + USER + ", " + PASS + ">";
    }
 
}