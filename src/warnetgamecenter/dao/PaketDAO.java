/*
 * DAO class untuk operasi database Paket
 */
package warnetgamecenter.dao;

import warnetgamecenter.config.DatabaseConnection;
import warnetgamecenter.model.Paket;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object untuk tabel tbl_paket
 */
public class PaketDAO {
    
    private Connection connection;
    
    public PaketDAO() {
        this.connection = DatabaseConnection.getConnection();
    }
    
    /**
     * Tambah paket baru (CREATE)
     */
    public boolean tambahPaket(Paket paket) {
        String query = "INSERT INTO tbl_paket (kode_paket, nama_paket, durasi, harga, deskripsi) " +
                       "VALUES (?, ?, ?, ?, ?)";
        
        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, paket.getKodePaket());
            ps.setString(2, paket.getNamaPaket());
            ps.setInt(3, paket.getDurasi());
            ps.setDouble(4, paket.getHarga());
            ps.setString(5, paket.getDeskripsi());
            
            int result = ps.executeUpdate();
            ps.close();
            
            return result > 0;
            
        } catch (SQLException e) {
            System.err.println("❌ Error tambah paket: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Ambil semua data paket (READ)
     */
    public List<Paket> getAllPaket() {
        List<Paket> listPaket = new ArrayList<>();
        String query = "SELECT * FROM tbl_paket ORDER BY id";
        
        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            
            while (rs.next()) {
                Paket paket = new Paket();
                paket.setId(rs.getInt("id"));
                paket.setKodePaket(rs.getString("kode_paket"));
                paket.setNamaPaket(rs.getString("nama_paket"));
                paket.setDurasi(rs.getInt("durasi"));
                paket.setHarga(rs.getDouble("harga"));
                paket.setDeskripsi(rs.getString("deskripsi"));
                
                listPaket.add(paket);
            }
            
            rs.close();
            stmt.close();
            
        } catch (SQLException e) {
            System.err.println("❌ Error get all paket: " + e.getMessage());
            e.printStackTrace();
        }
        
        return listPaket;
    }
    
    /**
     * Update data paket (UPDATE)
     */
    public boolean updatePaket(Paket paket) {
        String query = "UPDATE tbl_paket SET kode_paket=?, nama_paket=?, durasi=?, harga=?, deskripsi=? " +
                       "WHERE id=?";
        
        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, paket.getKodePaket());
            ps.setString(2, paket.getNamaPaket());
            ps.setInt(3, paket.getDurasi());
            ps.setDouble(4, paket.getHarga());
            ps.setString(5, paket.getDeskripsi());
            ps.setInt(6, paket.getId());
            
            int result = ps.executeUpdate();
            ps.close();
            
            return result > 0;
            
        } catch (SQLException e) {
            System.err.println("❌ Error update paket: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Hapus paket (DELETE)
     */
    public boolean hapusPaket(int id) {
        String query = "DELETE FROM tbl_paket WHERE id=?";
        
        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setInt(1, id);
            
            int result = ps.executeUpdate();
            ps.close();
            
            return result > 0;
            
        } catch (SQLException e) {
            System.err.println("❌ Error hapus paket: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Cari paket berdasarkan nama atau kode (SEARCH)
     */
    public List<Paket> cariPaket(String keyword) {
        List<Paket> listPaket = new ArrayList<>();
        String query = "SELECT * FROM tbl_paket WHERE nama_paket LIKE ? OR kode_paket LIKE ? ORDER BY id";
        
        try {
            PreparedStatement ps = connection.prepareStatement(query);
            String searchKeyword = "%" + keyword + "%";
            ps.setString(1, searchKeyword);
            ps.setString(2, searchKeyword);
            
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                Paket paket = new Paket();
                paket.setId(rs.getInt("id"));
                paket.setKodePaket(rs.getString("kode_paket"));
                paket.setNamaPaket(rs.getString("nama_paket"));
                paket.setDurasi(rs.getInt("durasi"));
                paket.setHarga(rs.getDouble("harga"));
                paket.setDeskripsi(rs.getString("deskripsi"));
                
                listPaket.add(paket);
            }
            
            rs.close();
            ps.close();
            
        } catch (SQLException e) {
            System.err.println("❌ Error cari paket: " + e.getMessage());
            e.printStackTrace();
        }
        
        return listPaket;
    }
    
    /**
     * Generate kode paket otomatis
     */
    public String generateKodePaket() {
        String query = "SELECT kode_paket FROM tbl_paket ORDER BY id DESC LIMIT 1";
        String kodePaket = "PKT001";
        
        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            
            if (rs.next()) {
                String lastKode = rs.getString("kode_paket");
                // Extract nomor dari PKT001 -> 001
                int nomor = Integer.parseInt(lastKode.substring(3));
                nomor++;
                kodePaket = String.format("PKT%03d", nomor);
            }
            
            rs.close();
            stmt.close();
            
        } catch (SQLException e) {
            System.err.println("❌ Error generate kode paket: " + e.getMessage());
        }
        
        return kodePaket;
    }
    
    /**
     * Get paket by ID
     */
    public Paket getPaketById(int id) {
        String query = "SELECT * FROM tbl_paket WHERE id = ?";
        Paket paket = null;
        
        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setInt(1, id);
            
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                paket = new Paket();
                paket.setId(rs.getInt("id"));
                paket.setKodePaket(rs.getString("kode_paket"));
                paket.setNamaPaket(rs.getString("nama_paket"));
                paket.setDurasi(rs.getInt("durasi"));
                paket.setHarga(rs.getDouble("harga"));
                paket.setDeskripsi(rs.getString("deskripsi"));
            }
            
            rs.close();
            ps.close();
            
        } catch (SQLException e) {
            System.err.println("❌ Error get paket by id: " + e.getMessage());
        }
        
        return paket;
    }
}
