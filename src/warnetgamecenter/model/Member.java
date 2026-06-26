/*
 * Model class untuk Member
 */
package warnetgamecenter.model;

import java.sql.Date;

/**
 * Class model untuk tabel tbl_member
 */
public class Member {
    private int id;
    private String noMember;
    private String nama;
    private String alamat;
    private String telepon;
    private Date tanggalDaftar;
    private String status;
    
    // Constructor kosong
    public Member() {
    }
    
    // Constructor lengkap
    public Member(int id, String noMember, String nama, String alamat, String telepon, 
                  Date tanggalDaftar, String status) {
        this.id = id;
        this.noMember = noMember;
        this.nama = nama;
        this.alamat = alamat;
        this.telepon = telepon;
        this.tanggalDaftar = tanggalDaftar;
        this.status = status;
    }
    
    // Constructor tanpa ID (untuk insert)
    public Member(String noMember, String nama, String alamat, String telepon, 
                  Date tanggalDaftar, String status) {
        this.noMember = noMember;
        this.nama = nama;
        this.alamat = alamat;
        this.telepon = telepon;
        this.tanggalDaftar = tanggalDaftar;
        this.status = status;
    }
    
    // Getter dan Setter
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getNoMember() {
        return noMember;
    }
    
    public void setNoMember(String noMember) {
        this.noMember = noMember;
    }
    
    public String getNama() {
        return nama;
    }
    
    public void setNama(String nama) {
        this.nama = nama;
    }
    
    public String getAlamat() {
        return alamat;
    }
    
    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }
    
    public String getTelepon() {
        return telepon;
    }
    
    public void setTelepon(String telepon) {
        this.telepon = telepon;
    }
    
    public Date getTanggalDaftar() {
        return tanggalDaftar;
    }
    
    public void setTanggalDaftar(Date tanggalDaftar) {
        this.tanggalDaftar = tanggalDaftar;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    @Override
    public String toString() {
        return "Member{" +
                "id=" + id +
                ", noMember='" + noMember + '\'' +
                ", nama='" + nama + '\'' +
                ", telepon='" + telepon + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
