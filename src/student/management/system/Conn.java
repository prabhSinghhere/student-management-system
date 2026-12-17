package student.management.system;

import java.sql.*;

public class Conn {
    
    Connection c;
    Statement s;

    Conn () {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            String dbPassword = System.getenv("DB_PASSWORD");
            if (dbPassword == null) {
                dbPassword = "YOUR_MYSQL_PASSWORD";
            }
            c = DriverManager.getConnection( "jdbc:mysql://127.0.0.1:3306/studentmanagementsystem", "root", dbPassword);
            s = c.createStatement();

            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
