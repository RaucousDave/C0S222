package COS221;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.ResultSet;

public class UserDAO {

    public static void main(String[] args) {
    DatabaseFunctions db = new DatabaseFunctions();
    Connection conn =  db.connect_to_db("tutdb", "postgres", "johanliebert");

    }
    
    
    
    public void register(Connection conn, String table_name, String username, String reg_number, String password){
        Statement statement;
        try {
            String query = String.format("insert into %s(username, reg_number, password) values('%s', '%s', '%s')", table_name, username, reg_number, password);
            statement = conn.createStatement();
            statement.executeUpdate(query);
            System.out.println("Row inserted");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void read_data(Connection conn, String table_name){
        Statement statement;
        ResultSet rs = null;

        try {
            String query = String.format("select * from %s", table_name);
            statement = conn.createStatement();
            rs = statement.executeQuery(query);
        } catch (Exception e) {
            System.out.println(e);
        }

    }

    public boolean login(Connection conn, String table_name, String username, String reg_number, String password){
        Statement statement;
        ResultSet rs = null;
        try {

            String hashedPassword = HashPassword.hashedPassword(password);
            String query = String.format("select password from %s where username = '%s' and reg_number = '%s'", table_name, username, reg_number);
            System.out.println("Query: " + query);
            statement = conn.createStatement();
            rs = statement.executeQuery(query);
            
            if(rs.next()){
                String storedHash = rs.getString("password");

                return hashedPassword.equals(storedHash);
            }
            return false;

        } catch (Exception e) {
            System.out.println(e);
            return false;
        }
    }
}
