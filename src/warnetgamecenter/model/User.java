/*
 * Model class untuk User (Admin/Operator)
 */
package warnetgamecenter.model;

/**
 * Class model untuk tabel tbl_user
 */
public class User {
    private int id;
    private String username;
    private String password;
    private String namaLengkap;
    private String level;
    
    // Constructor kosong
    public User() {
    }
    
    // Constructor dengan parameter
    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }
    
    // Constructor lengkap
    public User(int id, String username, String password, String namaLengkap, String level) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.namaLengkap = namaLengkap;
        this.level = level;
    }
    
    // Getter dan Setter
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getUsername() {
        return username;
    }
    
    public void setUsername(String username) {
        this.username = username;
    }
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
    
    public String getNamaLengkap() {
        return namaLengkap;
    }
    
    public void setNamaLengkap(String namaLengkap) {
        this.namaLengkap = namaLengkap;
    }
    
    public String getLevel() {
        return level;
    }
    
    public void setLevel(String level) {
        this.level = level;
    }
    
    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", username='" + username + '\'' +
                ", namaLengkap='" + namaLengkap + '\'' +
                ", level='" + level + '\'' +
                '}';
    }
}
