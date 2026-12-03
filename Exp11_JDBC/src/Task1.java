// Tharika sree R
// 2117250020477

import java.sql.*;

public class Task1 {
    public static void main(String[] a) {
        Connection con = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/college", "root", "password");
            System.out.println("Database Connected Successfully");

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM Student");

            int count = 0;
            System.out.println("\nStudent Details");
            while (rs.next()) {
                count++;
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Department: " + rs.getString("dept") + "\n");
            }

            if (count == 0)
                System.out.println("No records found.");

            rs.close();
            st.close();

        } catch (ClassNotFoundException e) {
            System.out.println("JDBC Driver not found: " + e.getMessage());

        } catch (SQLSyntaxErrorException e) {
            System.out.println("SQL Error: " + e.getMessage());

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());

        } finally {
            try { if (con != null) con.close(); } catch (SQLException e) {}
            System.out.println("Connection Closed");
            System.out.println("Tharika sree R");
            System.out.println("2117250020477");
        }
    }
}
