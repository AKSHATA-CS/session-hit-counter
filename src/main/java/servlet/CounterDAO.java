package servlet;

import java.sql.*;

public class CounterDAO {
    private String url = "jdbc:mysql://localhost:3306/counter_db";
    private String user = "root";
    private String password = "akshata@2806"; // Update with your password

    public int incrementAndGetTotal() {
        int count = 0;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(url, user, password);

            // 1. Update the count
            PreparedStatement update = conn.prepareStatement(
                "UPDATE site_stats SET total_hits = total_hits + 1 WHERE id = 1");
            update.executeUpdate();

            // 2. Get the new count
            PreparedStatement select = conn.prepareStatement(
                "SELECT total_hits FROM site_stats WHERE id = 1");
            ResultSet rs = select.executeQuery();
            
            if (rs.next()) {
                count = rs.getInt("total_hits");
            }
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return count;
    }
}
