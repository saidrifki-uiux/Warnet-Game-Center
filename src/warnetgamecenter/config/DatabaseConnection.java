/*
 * Database Connection Configuration
 * Menggunakan JDBC untuk koneksi ke MySQL
 */
package warnetgamecenter.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 * Kelas untuk manajemen koneksi database MySQL
 * Menggunakan Singleton Pattern
 */
public class DatabaseConnection {
    
    // Konfigurasi database - SESUAIKAN DENGAN SETTING MYSQL ANDA
    private static final String URL = "jdbc:mysql://localhost:3306/db_warnet";
    private static final String USER = "root"; // Ganti sesuai username MySQL Anda
    private static final String PASSWORD = ""; // Ganti sesuai password MySQL Anda
    
    private static Connection connection = null;
    
    /**
     * Mendapatkan koneksi ke database
     * @return Connection object
     */
    public static Connection getConnection() {
        if (connection == null) {
            try {
                // Load MySQL JDBC Driver
                Class.forName("com.mysql.cj.jdbc.Driver");
                
                // Buat koneksi
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("✅ Koneksi database berhasil!");
                
            } catch (ClassNotFoundException e) {
                JOptionPane.showMessageDialog(null, 
                    "Driver MySQL tidak ditemukan!\n" +
                    "Pastikan mysql-connector-j.jar sudah ditambahkan ke library project.\n\n" +
                    "Error: " + e.getMessage(),
                    "Error - Driver Not Found", 
                    JOptionPane.ERROR_MESSAGE);
                System.err.println("❌ Error: MySQL Driver tidak ditemukan - " + e.getMessage());
                
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, 
                    "Gagal koneksi ke database!\n" +
                    "Pastikan MySQL Server sudah berjalan dan konfigurasi database benar.\n\n" +
                    "Error: " + e.getMessage(),
                    "Error - Connection Failed", 
                    JOptionPane.ERROR_MESSAGE);
                System.err.println("❌ Error: Koneksi database gagal - " + e.getMessage());
            }
        }
        return connection;
    }
    
    /**
     * Menutup koneksi database
     */
    public static void closeConnection() {
        if (connection != null) {
            try {
                connection.close();
                connection = null;
                System.out.println("🔒 Koneksi database ditutup.");
            } catch (SQLException e) {
                System.err.println("❌ Error saat menutup koneksi: " + e.getMessage());
            }
        }
    }
    
    /**
     * Test koneksi database
     * @return true jika berhasil, false jika gagal
     */
    public static boolean testConnection() {
        try {
            Connection conn = getConnection();
            if (conn != null && !conn.isClosed()) {
                System.out.println("✅ Test koneksi database berhasil!");
                return true;
            }
        } catch (SQLException e) {
            System.err.println("❌ Test koneksi gagal: " + e.getMessage());
        }
        return false;
    }
}
