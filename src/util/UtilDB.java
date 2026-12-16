package util;

import java.sql.*;

public class UtilDB {

    public static Connection getConnexion() throws Exception{

        String url = "jdbc:mysql://localhost:3306/medical";
        String user = "root";
        String password = "";

        Connection c = null;

        
            Class.forName("com.mysql.cj.jdbc.Driver");

            c = DriverManager.getConnection(url, user, password);
            return c;
    }
}