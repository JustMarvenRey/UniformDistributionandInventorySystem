/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uniformdistribution.inventorysystem;
import java.sql.*;
/**
 *
 * @author Administrator
 */
public class DatabaseConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/uniform_system";
    private static final String USER = "root";  // change if needed
    private static final String PASS = "";      // your MySQL password

    public static Connection connect() {
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(URL, USER, PASS);
            System.out.println("✅ Database connected!");
        } catch (SQLException e) {
            System.out.println("❌ Database connection failed!");
            e.printStackTrace();
        }
        return conn;
    }
}

