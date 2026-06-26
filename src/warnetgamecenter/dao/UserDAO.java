/*
 * DAO class untuk operasi database User
 * Menggunakan PreparedStatement untuk keamanan (SQL Injection Prevention)
 */
package warnetgamecenter.dao;

import warnetgamecenter.config.DatabaseConnection;
import warnetgamecenter.model.User;
import java.sql.*;

/**
 * Data Access Object untuk tabel tbl_user
 */
public class UserDAO {
    
    private Connection connection;
    
    public UserDAO() {
        this.connection = DatabaseConnection.getConnection();
    }
    
    /**
     * Login - validasi username dan password
     * @param username
     * @param password
     * @return User object jika berhasil, null jika gagal
     */
    public User login(String username, String password) {
        User user = null;
        String query = "SELECT * FROM tbl_user WHERE username = ? AND password = ?";
        
        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, username);
            ps.setString(2, password);
            
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                user = new User();
                user.setId(rs.getInt("id"));
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));
                user.setNamaLengkap(rs.getString("nama_lengkap"));
                user.setLevel(rs.getString("level"));
            }
            
            rs.close();
            ps.close();
            
        } catch (SQLException e) {
            System.err.println("❌ Error login: " + e.getMessage());
            e.printStackTrace();
        }
        
        return user;
    }
    
    /**
     * Cek apakah username sudah ada
     * @param username
     * @return true jika sudah ada
     */
    public boolean isUsernameExists(String username) {
        String query = "SELECT COUNT(*) as total FROM tbl_user WHERE username = ?";
        
        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, username);
            
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                int total = rs.getInt("total");
                rs.close();
                ps.close();
                return total > 0;
            }
            
            rs.close();
            ps.close();
            
        } catch (SQLException e) {
            System.err.println("❌ Error cek username: " + e.getMessage());
        }
        
        return false;
    }
}
