package com.jdbc.practice;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionProvider {

    private static Connection con = null;

    // ✅ Update these values to match your database
    private static final String URL = "jdbc:mysql://localhost:3306/youtube";
    private static final String USER = "root";
    private static final String PASSWORD = "Sourajit@#005";

    public static Connection getConnection() {
        try {
            if (con == null || con.isClosed()) {
                // Load MySQL driver (only needed once)
                Class.forName("com.mysql.cj.jdbc.Driver");
                con = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("✅ Database connected successfully!");
            }
        } catch (ClassNotFoundException e) {
            System.err.println("❌ MySQL JDBC Driver not found. Add mysql-connector.jar to your classpath.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("❌ Database connection failed. Check your URL, username, or password.");
            e.printStackTrace();
        }
        return con;
    }
}
