/*
 * Main Class untuk Aplikasi Warnet Game Center
 * Tugas Akhir Pemrograman 2
 */
package warnetgamecenter;

import warnetgamecenter.config.DatabaseConnection;
import warnetgamecenter.view.LoginForm;
import javax.swing.JOptionPane;
import javax.swing.UIManager;

/**
 * Main Class
 * Entry point aplikasi
 */
public class WarnetGameCenter {
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Set Look and Feel ke sistem operasi
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.out.println("⚠️ Gagal set Look and Feel: " + e.getMessage());
        }
        
        // Test koneksi database
        System.out.println("=================================");
        System.out.println("🎮 WARNET GAME CENTER SYSTEM");
        System.out.println("=================================");
        System.out.println("Memulai aplikasi...");
        System.out.println("Testing koneksi database...");
        
        if (DatabaseConnection.testConnection()) {
            System.out.println("✅ Sistem siap digunakan!");
            System.out.println("=================================\n");
            
            // Jalankan form login
            java.awt.EventQueue.invokeLater(new Runnable() {
                public void run() {
                    new LoginForm().setVisible(true);
                }
            });
            
        } else {
            System.err.println("❌ Gagal koneksi database!");
            System.err.println("Pastikan:");
            System.err.println("1. MySQL Server sudah berjalan");
            System.err.println("2. Database 'db_warnet' sudah dibuat");
            System.err.println("3. Konfigurasi di DatabaseConnection.java sudah benar");
            System.err.println("=================================\n");
            
            JOptionPane.showMessageDialog(null,
                "Gagal koneksi ke database!\n\n" +
                "Pastikan:\n" +
                "1. MySQL Server sudah berjalan\n" +
                "2. Database 'db_warnet' sudah dibuat (import database.sql)\n" +
                "3. Konfigurasi di DatabaseConnection.java sudah benar\n\n" +
                "Aplikasi akan ditutup.",
                "Error - Database Connection",
                JOptionPane.ERROR_MESSAGE);
            
            System.exit(1);
        }
    }
}
