/*
 * Model class untuk Paket
 */
package warnetgamecenter.model;

/**
 * Class model untuk tabel tbl_paket
 */
public class Paket {
    private int id;
    private String kodePaket;
    private String namaPaket;
    private int durasi; // dalam menit
    private double harga;
    private String deskripsi;
    
    // Constructor kosong
    public Paket() {
    }
    
    // Constructor lengkap
    public Paket(int id, String kodePaket, String namaPaket, int durasi, double harga, String deskripsi) {
        this.id = id;
        this.kodePaket = kodePaket;
        this.namaPaket = namaPaket;
        this.durasi = durasi;
        this.harga = harga;
        this.deskripsi = deskripsi;
    }
    
    // Constructor tanpa ID (untuk insert)
    public Paket(String kodePaket, String namaPaket, int durasi, double harga, String deskripsi) {
        this.kodePaket = kodePaket;
        this.namaPaket = namaPaket;
        this.durasi = durasi;
        this.harga = harga;
        this.deskripsi = deskripsi;
    }
    
    // Getter dan Setter
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getKodePaket() {
        return kodePaket;
    }
    
    public void setKodePaket(String kodePaket) {
        this.kodePaket = kodePaket;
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
    
    public double getHarga() {
        return harga;
    }
    
    public void setHarga(double harga) {
        this.harga = harga;
    }
    
    public String getDeskripsi() {
        return deskripsi;
    }
    
    public void setDeskripsi(String deskripsi) {
        this.deskripsi = deskripsi;
    }
    
    @Override
    public String toString() {
        return namaPaket + " (" + durasi + " menit - Rp " + String.format("%,.0f", harga) + ")";
    }
}
