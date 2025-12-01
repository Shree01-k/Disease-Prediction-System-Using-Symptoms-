package org.techhub.dbConfig;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Properties;

public class DBInitilize {
    protected Connection conn;
    protected PreparedStatement pstmt;
    protected ResultSet rs;

    public DBInitilize() {
        try {
            // Load db.properties from classpath src/main/resources
            Properties p = new Properties();
            p.load(Thread.currentThread().getContextClassLoader()
                    .getResourceAsStream("db.properties"));

            String username = p.getProperty("username");
            String password = p.getProperty("password");
            String url = p.getProperty("url");
            String driverClass = p.getProperty("driver");

            Class.forName(driverClass);
            conn = DriverManager.getConnection(url, username, password);

            if (conn != null) {
                System.out.println("Database is Connected");
            } else {
                System.out.println("Database is NOT Connected");
            }
        } catch (Exception ex) {
            System.out.println("Error: " + ex);
        }
    }

    public static void main(String[] args) {
        new DBInitilize();
    }
}
