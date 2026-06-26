# 🎨 Panduan Lengkap Membuat GUI Forms di NetBeans

Karena file `.form` adalah binary dan hanya bisa dibuat melalui GUI Builder NetBeans, berikut panduan detail untuk membuat setiap form dengan drag-and-drop.

---

## 📝 Form 1: LoginForm.java

### Step 1: Buat JFrame Form
1. Klik kanan `warnetgamecenter.view` → New → **JFrame Form**
2. Class Name: `LoginForm`
3. Klik **Finish**

### Step 2: Design Form
**Komponen yang perlu ditambahkan:**

| Komponen | Variable Name | Text/Properties |
|----------|---------------|-----------------|
| JLabel | lblJudul | Text: "🎮 WARNET GAME CENTER" |
| JLabel | lblSubjudul | Text: "Sistem Manajemen Warnet" |
| JLabel | lblUsername | Text: "Username:" |
| JLabel | lblPassword | Text: "Password:" |
| JTextField | txtUsername | - |
| JPasswordField | txtPassword | - |
| JButton | btnLogin | Text: "Login" |
| JButton | btnBatal | Text: "Batal" |

**Layout Suggestion:**
- Gunakan **Free Design** (Absolute Layout) atau **GridBagLayout**
- Form size: 450 x 350

### Step 3: Set Properties
Untuk **Form (JFrame)**:
- Title: "Login - Warnet Game Center"
- Default Close Operation: EXIT_ON_CLOSE
- Resizable: false

### Step 4: Tambahkan Event Handlers

**btnLogin - ActionPerformed:**
```java
private void btnLoginActionPerformed(java.awt.event.ActionEvent evt) {
    String username = txtUsername.getText().trim();
    String password = new String(txtPassword.getPassword());
    
    // Validasi input
    if (username.isEmpty() || password.isEmpty()) {
        JOptionPane.showMessageDialog(this,
            "Username dan Password tidak boleh kosong!",
            "Validasi Error",
            JOptionPane.ERROR_MESSAGE);
        return;
    }
    
    // Proses login
    UserDAO userDAO = new UserDAO();
    User user = userDAO.login(username, password);
    
    if (user != null) {
        JOptionPane.showMessageDialog(this,
            "Login berhasil!\nSelamat datang, " + user.getNamaLengkap(),
            "Login Sukses",
            JOptionPane.INFORMATION_MESSAGE);
        
        // Buka menu utama
        new MenuUtama(user).setVisible(true);
        this.dispose();
        
    } else {
        JOptionPane.showMessageDialog(this,
            "Username atau Password salah!",
            "Login Gagal",
            JOptionPane.ERROR_MESSAGE);
        txtPassword.setText("");
        txtUsername.requestFocus();
    }
}
```

**btnBatal - ActionPerformed:**
```java
private void btnBatalActionPerformed(java.awt.event.ActionEvent evt) {
    int confirm = JOptionPane.showConfirmDialog(this,
        "Yakin ingin keluar dari aplikasi?",
        "Konfirmasi",
        JOptionPane.YES_NO_OPTION);
    
    if (confirm == JOptionPane.YES_OPTION) {
        System.exit(0);
    }
}
```

### Step 5: Tambahkan Import
```java
import warnetgamecenter.dao.UserDAO;
import warnetgamecenter.model.User;
import javax.swing.JOptionPane;
```

---

## 📝 Form 2: MenuUtama.java

### Step 1: Buat JFrame Form
1. Klik kanan `warnetgamecenter.view` → New → **JFrame Form**
2. Class Name: `MenuUtama`
3. Klik **Finish**

### Step 2: Design Form
**Komponen yang perlu ditambahkan:**

| Komponen | Variable Name | Text/Properties |
|----------|---------------|-----------------|
| JLabel | lblWelcome | Text: "Selamat Datang, [Nama User]" |
| JLabel | lblJudul | Text: "MENU UTAMA - WARNET GAME CENTER" |
| JButton | btnMember | Text: "📋 Data Member" |
| JButton | btnPaket | Text: "📦 Data Paket" |
| JButton | btnSesi | Text: "🎮 Data Sesi" |
| JButton | btnLaporan | Text: "📊 Laporan" |
| JButton | btnLogout | Text: "🚪 Logout" |
| JPanel | panelStats | (untuk menampilkan statistik) |

**Layout Suggestion:**
- Form size: 700 x 500
- Gunakan GridLayout untuk button menu

### Step 3: Tambahkan Constructor Custom
```java
private User currentUser;

public MenuUtama(User user) {
    initComponents();
    this.currentUser = user;
    setLocationRelativeTo(null); // Center form
    lblWelcome.setText("Selamat Datang, " + user.getNamaLengkap() + " (" + user.getLevel() + ")");
}
```

### Step 4: Event Handlers

**btnMember - ActionPerformed:**
```java
private void btnMemberActionPerformed(java.awt.event.ActionEvent evt) {
    new MemberForm().setVisible(true);
}
```

**btnPaket - ActionPerformed:**
```java
private void btnPaketActionPerformed(java.awt.event.ActionEvent evt) {
    new PaketForm().setVisible(true);
}
```

**btnSesi - ActionPerformed:**
```java
private void btnSesiActionPerformed(java.awt.event.ActionEvent evt) {
    new SesiForm().setVisible(true);
}
```

**btnLaporan - ActionPerformed:**
```java
private void btnLaporanActionPerformed(java.awt.event.ActionEvent evt) {
    new LaporanForm().setVisible(true);
}
```

**btnLogout - ActionPerformed:**
```java
private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {
    int confirm = JOptionPane.showConfirmDialog(this,
        "Yakin ingin logout?",
        "Konfirmasi Logout",
        JOptionPane.YES_NO_OPTION);
    
    if (confirm == JOptionPane.YES_OPTION) {
        new LoginForm().setVisible(true);
        this.dispose();
    }
}
```

---

## 📝 Form 3: MemberForm.java

### Step 1: Buat JFrame Form
1. Klik kanan `warnetgamecenter.view` → New → **JFrame Form**
2. Class Name: `MemberForm`
3. Klik **Finish**

### Step 2: Design Form
**Komponen yang perlu ditambahkan:**

**Panel Input (atas):**
| Komponen | Variable Name | Text/Label |
|----------|---------------|------------|
| JLabel | - | "No Member:" |
| JTextField | txtNoMember | - |
| JLabel | - | "Nama:" |
| JTextField | txtNama | - |
| JLabel | - | "Alamat:" |
| JTextArea | txtAlamat | - |
| JLabel | - | "Telepon:" |
| JTextField | txtTelepon | - |
| JLabel | - | "Tanggal Daftar:" |
| JTextField | txtTanggalDaftar | (format: yyyy-MM-dd) |
| JComboBox | cmbStatus | Items: "aktif", "nonaktif" |

**Panel Button:**
| Komponen | Variable Name | Text |
|----------|---------------|------|
| JButton | btnTambah | "Tambah" |
| JButton | btnUbah | "Ubah" |
| JButton | btnHapus | "Hapus" |
| JButton | btnBatal | "Batal" |
| JTextField | txtCari | - |
| JButton | btnCari | "Cari" |

**Panel Tabel (bawah):**
| Komponen | Variable Name |
|----------|---------------|
| JTable | tblMember |
| JScrollPane | jScrollPane1 |

### Step 3: Buat Method Helper
```java
private void loadDataMember() {
    DefaultTableModel model = new DefaultTableModel();
    model.addColumn("ID");
    model.addColumn("No Member");
    model.addColumn("Nama");
    model.addColumn("Alamat");
    model.addColumn("Telepon");
    model.addColumn("Tanggal Daftar");
    model.addColumn("Status");
    
    MemberDAO memberDAO = new MemberDAO();
    List<Member> listMember = memberDAO.getAllMember();
    
    for (Member member : listMember) {
        model.addRow(new Object[]{
            member.getId(),
            member.getNoMember(),
            member.getNama(),
            member.getAlamat(),
            member.getTelepon(),
            member.getTanggalDaftar(),
            member.getStatus()
        });
    }
    
    tblMember.setModel(model);
    tblMember.getColumnModel().getColumn(0).setMinWidth(0);
    tblMember.getColumnModel().getColumn(0).setMaxWidth(0); // Hide ID column
}

private void clearForm() {
    txtNoMember.setText("");
    txtNama.setText("");
    txtAlamat.setText("");
    txtTelepon.setText("");
    txtTanggalDaftar.setText("");
    cmbStatus.setSelectedIndex(0);
    txtNama.requestFocus();
}

private void autoGenerateNoMember() {
    MemberDAO memberDAO = new MemberDAO();
    String noMember = memberDAO.generateNoMember();
    txtNoMember.setText(noMember);
}
```

### Step 4: Event Handlers

**Form - WindowOpened:**
```java
private void formWindowOpened(java.awt.event.WindowEvent evt) {
    loadDataMember();
    autoGenerateNoMember();
}
```

**btnTambah - ActionPerformed:**
```java
private void btnTambahActionPerformed(java.awt.event.ActionEvent evt) {
    // Validasi input
    if (txtNoMember.getText().trim().isEmpty() ||
        txtNama.getText().trim().isEmpty() ||
        txtTelepon.getText().trim().isEmpty() ||
        txtTanggalDaftar.getText().trim().isEmpty()) {
        
        JOptionPane.showMessageDialog(this,
            "Semua field harus diisi!",
            "Validasi Error",
            JOptionPane.ERROR_MESSAGE);
        return;
    }
    
    try {
        // Buat object Member
        Member member = new Member();
        member.setNoMember(txtNoMember.getText().trim());
        member.setNama(txtNama.getText().trim());
        member.setAlamat(txtAlamat.getText().trim());
        member.setTelepon(txtTelepon.getText().trim());
        member.setTanggalDaftar(Date.valueOf(txtTanggalDaftar.getText().trim()));
        member.setStatus(cmbStatus.getSelectedItem().toString());
        
        // Simpan ke database
        MemberDAO memberDAO = new MemberDAO();
        if (memberDAO.tambahMember(member)) {
            JOptionPane.showMessageDialog(this,
                "Data member berhasil ditambahkan!",
                "Sukses",
                JOptionPane.INFORMATION_MESSAGE);
            
            clearForm();
            loadDataMember();
            autoGenerateNoMember();
        } else {
            JOptionPane.showMessageDialog(this,
                "Gagal menambahkan data member!",
                "Error",
                JOptionPane.ERROR_MESSAGE);
        }
        
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this,
            "Error: " + e.getMessage(),
            "Error",
            JOptionPane.ERROR_MESSAGE);
    }
}
```

**tblMember - MouseClicked:**
```java
private void tblMemberMouseClicked(java.awt.event.MouseEvent evt) {
    int row = tblMember.getSelectedRow();
    if (row != -1) {
        txtNoMember.setText(tblMember.getValueAt(row, 1).toString());
        txtNama.setText(tblMember.getValueAt(row, 2).toString());
        txtAlamat.setText(tblMember.getValueAt(row, 3).toString());
        txtTelepon.setText(tblMember.getValueAt(row, 4).toString());
        txtTanggalDaftar.setText(tblMember.getValueAt(row, 5).toString());
        cmbStatus.setSelectedItem(tblMember.getValueAt(row, 6).toString());
    }
}
```

**btnCari - ActionPerformed:**
```java
private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {
    String keyword = txtCari.getText().trim();
    
    if (keyword.isEmpty()) {
        loadDataMember();
        return;
    }
    
    DefaultTableModel model = new DefaultTableModel();
    model.addColumn("ID");
    model.addColumn("No Member");
    model.addColumn("Nama");
    model.addColumn("Alamat");
    model.addColumn("Telepon");
    model.addColumn("Tanggal Daftar");
    model.addColumn("Status");
    
    MemberDAO memberDAO = new MemberDAO();
    List<Member> listMember = memberDAO.cariMember(keyword);
    
    for (Member member : listMember) {
        model.addRow(new Object[]{
            member.getId(),
            member.getNoMember(),
            member.getNama(),
            member.getAlamat(),
            member.getTelepon(),
            member.getTanggalDaftar(),
            member.getStatus()
        });
    }
    
    tblMember.setModel(model);
}
```

### Step 5: Tambahkan Import
```java
import warnetgamecenter.dao.MemberDAO;
import warnetgamecenter.model.Member;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.sql.Date;
import java.util.List;
```

---

## 📝 Form 4: PaketForm.java

**Struktur sama dengan MemberForm**, tapi dengan field:
- Kode Paket (auto-generate)
- Nama Paket
- Durasi (menit)
- Harga
- Deskripsi

---

## 📝 Form 5: SesiForm.java

**Komponen tambahan:**
- JComboBox untuk pilih Member (load dari database)
- JComboBox untuk pilih Paket (load dari database)
- Auto-fill nama member, nama paket, durasi, dan biaya saat paket dipilih
- Field No Komputer
- Status (aktif/selesai)

---

## 📝 Form 6: LaporanForm.java

**Komponen:**
- JTable untuk tampilkan data
- JButton untuk pilih jenis laporan (Member/Paket/Sesi)
- JButton untuk Print/Export

---

## 🎯 Tips Penting

1. **Set Variable Name** untuk semua komponen yang akan diakses di kode
2. **Gunakan Event Handler** yang tepat (ActionPerformed untuk button, MouseClicked untuk tabel)
3. **Validasi input** sebelum menyimpan ke database
4. **Refresh tabel** setelah operasi CRUD
5. **Center form** dengan `setLocationRelativeTo(null)`

---

## ✅ Checklist untuk Setiap Form

- [ ] Layout rapi dan proporsional
- [ ] Semua komponen punya Variable Name
- [ ] Event handler sudah ditambahkan
- [ ] Validasi input berfungsi
- [ ] CRUD berfungsi dengan baik
- [ ] Tabel auto-refresh setelah operasi
- [ ] Form bisa dibuka dan ditutup dengan benar

---

**Happy Coding! 🚀**
