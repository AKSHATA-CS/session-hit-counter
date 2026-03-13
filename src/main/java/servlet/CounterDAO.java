package servlet;

import java.sql.*;

public class CounterDAO {
    private String url = "jdbc:mysql://localhost:3306/counter_db?useSSL=false&allowPublicKeyRetrieval=true";
    private String user = "root";
    private String password = "akshata@2806";

    // 1. Create user and return their unique ID
    public int loginUser(String name) {
        int generatedId = 0;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection conn = DriverManager.getConnection(url, user, password)) {
                String sql = "INSERT INTO site_stats (username, total_hits) VALUES (?, 0)";
                PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
                pstmt.setString(1, name);
                pstmt.executeUpdate();

                ResultSet rs = pstmt.getGeneratedKeys();
                if (rs.next()) {
                    generatedId = rs.getInt(1);
                }
            }
        } catch (Exception e) { e.printStackTrace(); }
        return generatedId;
    }

    // 2. Increment hits for a specific ID
    public void incrementHits(int userId) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection conn = DriverManager.getConnection(url, user, password)) {
                String sql = "UPDATE site_stats SET total_hits = total_hits + 1 WHERE id = ?";
                PreparedStatement pstmt = conn.prepareStatement(sql);
                pstmt.setInt(1, userId);
                pstmt.executeUpdate();
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    // 3. Get sum of ALL hits from ALL users
    public int getTotalWorldHits() {
        int total = 0;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection conn = DriverManager.getConnection(url, user, password)) {
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery("SELECT SUM(total_hits) FROM site_stats");
                if (rs.next()) { total = rs.getInt(1); }
            }
        } catch (Exception e) { e.printStackTrace(); }
        return total;
    }
}