package org.example.AssessementQ1;

import java.sql.*;

public class Q9JDBCstudent {
    public static void main(String[] args) {
        // JDBC URL, username and password of MySQL server
        String url = "jdbc:mysql://localhost:3306/school";
        String user = "root";
        String password = "anubk";

        // Query to execute
        String query = "SELECT * FROM student";

        // Try-with-resources for automatic resource management
        try (Connection con = DriverManager.getConnection(url, user, password);
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            System.out.println("ID\tName\tEmail");
            System.out.println("-------------------------------");

            // Iterate through the result set and print records
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String email = rs.getString("email");

                // Print the values formatted with tabs
                System.out.printf("%d\t%s\t%s%n", id, name, email);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
