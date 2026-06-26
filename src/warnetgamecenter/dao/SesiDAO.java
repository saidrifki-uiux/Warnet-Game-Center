/*
 * DAO class untuk operasi database Sesi (Transaksi)
 */
package warnetgamecenter.dao;

import warnetgamecenter.config.DatabaseConnection;
import warnetgamecenter.model.Sesi;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object untuk tabel tbl_sesi
 */
public class SesiDAO {
    
    private Connection connection;
    
    public SesiDAO() {
        this.connection = DatabaseConnection.getConnection();
    }
    
    /**
     * Tambah sesi baru (CREATE)
     */
    public boolean tambahSesi(Sesi sesi) {
        String query = "INSERT INTO tbl_sesi (no_sesi, id_member, kode_paket, nama_member, nama_paket, " +
                       "durasi, biaya, tanggal_sesi, no_komputer, status) " +
                       "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, sesi.getNoSesi());
            ps.setInt(2, sesi.getIdMember());
            ps.setString(3, sesi.getKodePaket());
            ps.setString(4, sesi.getNamaMember());
            ps.setString(5, sesi.getNamaPaket());
            ps.setInt(6, sesi.getDurasi());
            ps.setDouble(7, sesi.getBiaya());
            ps.setTimestamp(8, sesi.getTanggalSesi());
            ps.setString(9, sesi.getNoKomputer());
            ps.setString(10, sesi.getStatus());
            
            int result = ps.executeUpdate();
            ps.close();
            
            return result > 0;
            
        } catch (SQLException e) {
            System.err.println("❌ Error tambah sesi: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Ambil semua data sesi (READ)
     */
    public List<Sesi> getAllSesi() {
        List<Sesi> listSesi = new ArrayList<>();
        String query = "SELECT * FROM tbl_sesi ORDER BY id DESC";
        
        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            
            while (rs.next()) {
                Sesi sesi = new Sesi();
                sesi.setId(rs.getInt("id"));
                sesi.setNoSesi(rs.getString("no_sesi"));
                sesi.setIdMember(rs.getInt("id_member"));
                sesi.setKodePaket(rs.getString("kode_paket"));
                sesi.setNamaMember(rs.getString("nama_member"));
                sesi.setNamaPaket(rs.getString("nama_paket"));
                sesi.setDurasi(rs.getInt("durasi"));
                sesi.setBiaya(rs.getDouble("biaya"));
                sesi.setTanggalSesi(rs.getTimestamp("tanggal_sesi"));
                sesi.setNoKomputer(rs.getString("no_komputer"));
                sesi.setStatus(rs.getString("status"));
                
                listSesi.add(sesi);
            }
            
            rs.close();
            stmt.close();
            
        } catch (SQLException e) {
            System.err.println("❌ Error get all sesi: " + e.getMessage());
            e.printStackTrace();
        }
        
        return listSesi;
    }
    
    /**
     * Update data sesi (UPDATE)
     */
    public boolean updateSesi(Sesi sesi) {
        String query = "UPDATE tbl_sesi SET no_sesi=?, id_member=?, kode_paket=?, nama_member=?, " +
                       "nama_paket=?, durasi=?, biaya=?, tanggal_sesi=?, no_komputer=?, status=? " +
                       "WHERE id=?";
        
        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, sesi.getNoSesi());
            ps.setInt(2, sesi.getIdMember());
            ps.setString(3, sesi.getKodePaket());
            ps.setString(4, sesi.getNamaMember());
            ps.setString(5, sesi.getNamaPaket());
            ps.setInt(6, sesi.getDurasi());
            ps.setDouble(7, sesi.getBiaya());
            ps.setTimestamp(8, sesi.getTanggalSesi());
            ps.setString(9, sesi.getNoKomputer());
            ps.setString(10, sesi.getStatus());
            ps.setInt(11, sesi.getId());
            
            int result = ps.executeUpdate();
            ps.close();
            
            return result > 0;
            
        } catch (SQLException e) {
            System.err.println("❌ Error update sesi: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Hapus sesi (DELETE)
     */
    public boolean hapusSesi(int id) {
        String query = "DELETE FROM tbl_sesi WHERE id=?";
        
        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setInt(1, id);
            
            int result = ps.executeUpdate();
            ps.close();
            
            return result > 0;
            
        } catch (SQLException e) {
            System.err.println("❌ Error hapus sesi: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Cari sesi berdasarkan nomor atau nama member (SEARCH)
     */
    public List<Sesi> cariSesi(String keyword) {
        List<Sesi> listSesi = new ArrayList<>();
        String query = "SELECT * FROM tbl_sesi WHERE nama_member LIKE ? OR no_sesi LIKE ? ORDER BY id DESC";
        
        try {
            PreparedStatement ps = connection.prepareStatement(query);
            String searchKeyword = "%" + keyword + "%";
            ps.setString(1, searchKeyword);
            ps.setString(2, searchKeyword);
            
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                Sesi sesi = new Sesi();
                sesi.setId(rs.getInt("id"));
                sesi.setNoSesi(rs.getString("no_sesi"));
                sesi.setIdMember(rs.getInt("id_member"));
                sesi.setKodePaket(rs.getString("kode_paket"));
                sesi.setNamaMember(rs.getString("nama_member"));
                sesi.setNamaPaket(rs.getString("nama_paket"));
                sesi.setDurasi(rs.getInt("durasi"));
                sesi.setBiaya(rs.getDouble("biaya"));
                sesi.setTanggalSesi(rs.getTimestamp("tanggal_sesi"));
                sesi.setNoKomputer(rs.getString("no_komputer"));
                sesi.setStatus(rs.getString("status"));
                
                listSesi.add(sesi);
            }
            
            rs.close();
            ps.close();
            
        } catch (SQLException e) {
            System.err.println("❌ Error cari sesi: " + e.getMessage());
            e.printStackTrace();
        }
        
        return listSesi;
    }
    
    /**
     * Generate nomor sesi otomatis
     */
    public String generateNoSesi() {
        String query = "SELECT no_sesi FROM tbl_sesi ORDER BY id DESC LIMIT 1";
        String noSesi = "SESI001";
        
        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            
            if (rs.next()) {
                String lastNo = rs.getString("no_sesi");
                // Extract nomor dari SESI001 -> 001
                int nomor = Integer.parseInt(lastNo.substring(4));
                nomor++;
                noSesi = String.format("SESI%03d", nomor);
            }
            
            rs.close();
            stmt.close();
            
        } catch (SQLException e) {
            System.err.println("❌ Error generate no sesi: " + e.getMessage());
        }
        
        return noSesi;
    }
    
    /**
     * Get total pendapatan dari semua sesi
     */
    public double getTotalPendapatan() {
        String query = "SELECT SUM(biaya) as total FROM tbl_sesi";
        double total = 0;
        
        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            
            if (rs.next()) {
                total = rs.getDouble("total");
            }
            
            rs.close();
            stmt.close();
            
        } catch (SQLException e) {
            System.err.println("❌ Error get total pendapatan: " + e.getMessage());
        }
        
        return total;
    }
    
    /**
     * Get jumlah sesi aktif
     */
    public int getJumlahSesiAktif() {
        String query = "SELECT COUNT(*) as total FROM tbl_sesi WHERE status = 'aktif'";
        int total = 0;
        
        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            
            if (rs.next()) {
                total = rs.getInt("total");
            }
            
            rs.close();
            stmt.close();
            
        } catch (SQLException e) {
            System.err.println("❌ Error get jumlah sesi aktif: " + e.getMessage());
        }
        
        return total;
    }
}
