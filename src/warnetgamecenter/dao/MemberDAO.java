/*
 * DAO class untuk operasi database Member
 * Menggunakan PreparedStatement untuk keamanan
 */
package warnetgamecenter.dao;

import warnetgamecenter.config.DatabaseConnection;
import warnetgamecenter.model.Member;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object untuk tabel tbl_member
 */
public class MemberDAO {
    
    private Connection connection;
    
    public MemberDAO() {
        this.connection = DatabaseConnection.getConnection();
    }
    
    /**
     * Tambah member baru (CREATE)
     */
    public boolean tambahMember(Member member) {
        String query = "INSERT INTO tbl_member (no_member, nama, alamat, telepon, tanggal_daftar, status) " +
                       "VALUES (?, ?, ?, ?, ?, ?)";
        
        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, member.getNoMember());
            ps.setString(2, member.getNama());
            ps.setString(3, member.getAlamat());
            ps.setString(4, member.getTelepon());
            ps.setDate(5, member.getTanggalDaftar());
            ps.setString(6, member.getStatus());
            
            int result = ps.executeUpdate();
            ps.close();
            
            return result > 0;
            
        } catch (SQLException e) {
            System.err.println("❌ Error tambah member: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Ambil semua data member (READ)
     */
    public List<Member> getAllMember() {
        List<Member> listMember = new ArrayList<>();
        String query = "SELECT * FROM tbl_member ORDER BY id DESC";
        
        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            
            while (rs.next()) {
                Member member = new Member();
                member.setId(rs.getInt("id"));
                member.setNoMember(rs.getString("no_member"));
                member.setNama(rs.getString("nama"));
                member.setAlamat(rs.getString("alamat"));
                member.setTelepon(rs.getString("telepon"));
                member.setTanggalDaftar(rs.getDate("tanggal_daftar"));
                member.setStatus(rs.getString("status"));
                
                listMember.add(member);
            }
            
            rs.close();
            stmt.close();
            
        } catch (SQLException e) {
            System.err.println("❌ Error get all member: " + e.getMessage());
            e.printStackTrace();
        }
        
        return listMember;
    }
    
    /**
     * Update data member (UPDATE)
     */
    public boolean updateMember(Member member) {
        String query = "UPDATE tbl_member SET no_member=?, nama=?, alamat=?, telepon=?, " +
                       "tanggal_daftar=?, status=? WHERE id=?";
        
        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, member.getNoMember());
            ps.setString(2, member.getNama());
            ps.setString(3, member.getAlamat());
            ps.setString(4, member.getTelepon());
            ps.setDate(5, member.getTanggalDaftar());
            ps.setString(6, member.getStatus());
            ps.setInt(7, member.getId());
            
            int result = ps.executeUpdate();
            ps.close();
            
            return result > 0;
            
        } catch (SQLException e) {
            System.err.println("❌ Error update member: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Hapus member (DELETE)
     */
    public boolean hapusMember(int id) {
        String query = "DELETE FROM tbl_member WHERE id=?";
        
        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setInt(1, id);
            
            int result = ps.executeUpdate();
            ps.close();
            
            return result > 0;
            
        } catch (SQLException e) {
            System.err.println("❌ Error hapus member: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Cari member berdasarkan nama atau nomor (SEARCH)
     */
    public List<Member> cariMember(String keyword) {
        List<Member> listMember = new ArrayList<>();
        String query = "SELECT * FROM tbl_member WHERE nama LIKE ? OR no_member LIKE ? ORDER BY id DESC";
        
        try {
            PreparedStatement ps = connection.prepareStatement(query);
            String searchKeyword = "%" + keyword + "%";
            ps.setString(1, searchKeyword);
            ps.setString(2, searchKeyword);
            
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                Member member = new Member();
                member.setId(rs.getInt("id"));
                member.setNoMember(rs.getString("no_member"));
                member.setNama(rs.getString("nama"));
                member.setAlamat(rs.getString("alamat"));
                member.setTelepon(rs.getString("telepon"));
                member.setTanggalDaftar(rs.getDate("tanggal_daftar"));
                member.setStatus(rs.getString("status"));
                
                listMember.add(member);
            }
            
            rs.close();
            ps.close();
            
        } catch (SQLException e) {
            System.err.println("❌ Error cari member: " + e.getMessage());
            e.printStackTrace();
        }
        
        return listMember;
    }
    
    /**
     * Generate nomor member otomatis
     */
    public String generateNoMember() {
        String query = "SELECT no_member FROM tbl_member ORDER BY id DESC LIMIT 1";
        String noMember = "MBR001";
        
        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            
            if (rs.next()) {
                String lastNo = rs.getString("no_member");
                // Extract nomor dari MBR001 -> 001
                int nomor = Integer.parseInt(lastNo.substring(3));
                nomor++;
                noMember = String.format("MBR%03d", nomor);
            }
            
            rs.close();
            stmt.close();
            
        } catch (SQLException e) {
            System.err.println("❌ Error generate no member: " + e.getMessage());
        }
        
        return noMember;
    }
    
    /**
     * Cek apakah nomor member sudah ada
     */
    public boolean isNoMemberExists(String noMember) {
        String query = "SELECT COUNT(*) as total FROM tbl_member WHERE no_member = ?";
        
        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, noMember);
            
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
            System.err.println("❌ Error cek no member: " + e.getMessage());
        }
        
        return false;
    }
}
