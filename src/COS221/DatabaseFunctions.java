package COS221;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;

class DatabaseFunctions {
    public Connection connect_to_db(String dbname, String user, String pass){
        Connection conn = null;
        
        try {
            Class.forName("org.postgresql.Driver");
            conn =  DriverManager.getConnection("jdbc:postgresql://localhost:5432/"+dbname, user, pass);

            if(conn!=null){
                System.out.println("Connection Established");
            }
            else{
                System.out.println("Connection Failed");
            }
        } catch (Exception e) {
            System.out.println(e);
        }
        return conn;
    }

    public void create_table(Connection conn, String table_name){
        Statement statement;
        try {
            String query = "create table "+table_name+"(studentid SERIAL, reg_number varchar(13) not null unique check(reg_number ~ '^[0-9]{2}/[A-Z]{2}/[A-Z]{2}/[0-9]{3,4}'), username varchar(50) not null, password varchar(64) not null, primary key(studentid))";
            statement = conn.createStatement();
            statement.executeUpdate(query);
            System.out.println("Table created");
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
