/*
 * Model class untuk Sesi (Transaksi)
 */
package warnetgamecenter.model;

import java.sql.Timestamp;

/**
 * Class model untuk tabel tbl_sesi
 */
public class Sesi {
    private int id;
    private String noSesi;
    private int idMember;
    private String kodePaket;
    private String namaMember;
    private String namaPaket;
    private int durasi; // dalam menit
    private double biaya;
    private Timestamp tanggalSesi;
    private String noKomputer;
    private String status;
    
    // Constructor kosong
    public Sesi() {
    }
    
    // Constructor lengkap
    public Sesi(int id, String noSesi, int idMember, String kodePaket, String namaMember, 
                String namaPaket, int durasi, double biaya, Timestamp tanggalSesi, 
                String noKomputer, String status) {
        this.id = id;
        this.noSesi = noSesi;
        this.idMember = idMember;
        this.kodePaket = kodePaket;
        this.namaMember = namaMember;
        this.namaPaket = namaPaket;
        this.durasi = durasi;
        this.biaya = biaya;
        this.tanggalSesi = tanggalSesi;
        this.noKomputer = noKomputer;
        this.status = status;
    }
    
    // Constructor tanpa ID (untuk insert)
    public Sesi(String noSesi, int idMember, String kodePaket, String namaMember, 
                String namaPaket, int durasi, double biaya, Timestamp tanggalSesi, 
                String noKomputer, String status) {
        this.noSesi = noSesi;
        this.idMember = idMember;
        this.kodePaket = kodePaket;
        this.namaMember = namaMember;
        this.namaPaket = namaPaket;
        this.durasi = durasi;
        this.biaya = biaya;
        this.tanggalSesi = tanggalSesi;
        this.noKomputer = noKomputer;
        this.status = status;
    }
    
    // Getter dan Setter
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getNoSesi() {
        return noSesi;
    }
    
    public void setNoSesi(String noSesi) {
        this.noSesi = noSesi;
    }
    
    public int getIdMember() {
        return idMember;
    }
    
    public void setIdMember(int idMember) {
        this.idMember = idMember;
    }
    
    public String getKodePaket() {
        return kodePaket;
    }
    
    public void setKodePaket(String kodePaket) {
        this.kodePaket = kodePaket;
    }
    
    public String getNamaMember() {
        return namaMember;
    }
    
    public void setNamaMember(String namaMember) {
        this.namaMember = namaMember;
    }
    
    public String getNamaPaket() {
        return namaPaket;
    }
    
    public void setNamaPaket(String namaPaket) {
        this.namaPaket = namaPaket;
    }
    
    public int getDurasi() {
        return durasi;
    }
    
    public void setDurasi(int durasi) {
        this.durasi = durasi;
    }
    
    public double getBiaya() {
        return biaya;
    }
    
    public void setBiaya(double biaya) {
        this.biaya = biaya;
    }
    
    public Timestamp getTanggalSesi() {
        return tanggalSesi;
    }
    
    public void setTanggalSesi(Timestamp tanggalSesi) {
        this.tanggalSesi = tanggalSesi;
    }
    
    public String getNoKomputer() {
        return noKomputer;
    }
    
    public void setNoKomputer(String noKomputer) {
        this.noKomputer = noKomputer;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    @Override
    public String toString() {
        return "Sesi{" +
                "noSesi='" + noSesi + '\'' +
                ", namaMember='" + namaMember + '\'' +
                ", namaPaket='" + namaPaket + '\'' +
                ", durasi=" + durasi +
                ", biaya=" + biaya +
                ", status='" + status + '\'' +
                '}';
    }
}
