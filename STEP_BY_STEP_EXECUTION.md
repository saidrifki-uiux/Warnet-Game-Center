# 🚀 STEP-BY-STEP EXECUTION GUIDE
## Panduan Eksekusi Project Warnet Game Center dari Awal sampai Selesai

---

## 📌 OVERVIEW

Project ini terdiri dari:
- **16 file Java** yang sudah dibuat otomatis ✅
- **6 file GUI Form** yang perlu dibuat manual di NetBeans GUI Builder ⚠️
- **1 file database SQL** yang perlu diimport ⚠️
- **1 file MySQL Connector JAR** yang perlu didownload ⚠️

**Total estimasi waktu: 3-4 jam**

---

## 🎯 PHASE 1: PERSIAPAN (30 menit)

### ✅ STEP 1.1: Install Software (Jika belum)

**A. Cek Java JDK 21**
```bash
java -version
```
Harus muncul: `java version "21.x.x"`

**B. Cek NetBeans 21**
- Buka NetBeans, cek di Help → About

**C. Install MySQL Server**

**Pilihan 1: XAMPP (Recommended)**
1. Download: https://www.apachefriends.org/download.html
2. Install dengan setting default
3. Buka XAMPP Control Panel
4. Start **Apache** dan **MySQL**
5. Tunggu sampai hijau (Running)

**Pilihan 2: Laragon**
1. Download: https://laragon.org/download/
2. Install
3. Klik "Start All"

### ✅ STEP 1.2: Download MySQL Connector

1. Download dari: https://dev.mysql.com/downloads/connector/j/
2. Pilih: **Platform Independent** (ZIP Archive)
3. Extract ZIP file
4. Ambil file: `mysql-connector-j-8.3.0.jar`
5. Simpan di folder yang mudah diakses (misal: Desktop)

### ✅ STEP 1.3: Setup Database

1. Buka browser → http://localhost/phpmyadmin
2. Klik **"New"** atau **"Baru"** di sidebar kiri
3. Nama database: `db_warnet`
4. Collation: `utf8mb4_general_ci`
5. Klik **"Create"** atau **"Buat"**

6. Klik database `db_warnet` yang baru dibuat
7. Klik tab **"Import"**
8. Klik **"Choose File"** atau **"Pilih File"**
9. Browse ke file `database.sql` dari project ini
10. Scroll ke bawah, klik **"Go"** atau **"Kirim"**

**Verifikasi:**
- Harus ada 4 tabel: `tbl_user`, `tbl_member`, `tbl_paket`, `tbl_sesi`
- Klik setiap tabel, harus ada data sample

---

## 🎯 PHASE 2: SETUP PROJECT NETBEANS (30 menit)

### ✅ STEP 2.1: Buat Project Baru

1. Buka **NetBeans 21**
2. File → **New Project** (atau tekan Ctrl+Shift+N)
3. Categories: **Java with Ant**
4. Projects: **Java Application**
5. Klik **Next**

6. **Project Name**: `WarnetGameCenter`
7. **Project Location**: Pilih folder yang mudah diakses (misal: `D:\Projects\`)
8. ✅ **Centang** "Create Main Class"
9. **Main Class**: `warnetgamecenter.WarnetGameCenter`
10. Klik **Finish**

### ✅ STEP 2.2: Buat Struktur Package

**A. Buat Package: config**
1. Klik kanan pada package `warnetgamecenter` di **Projects** window
2. New → **Java Package**
3. Package Name: `warnetgamecenter.config`
4. Klik **Finish**

**B. Buat Package: model**
1. Klik kanan pada `warnetgamecenter`
2. New → **Java Package**
3. Package Name: `warnetgamecenter.model`
4. Finish

**C. Buat Package: dao**
1. Klik kanan pada `warnetgamecenter`
2. New → **Java Package**
3. Package Name: `warnetgamecenter.dao`
4. Finish

**D. Buat Package: view**
1. Klik kanan pada `warnetgamecenter`
2. New → **Java Package**
3. Package Name: `warnetgamecenter.view`
4. Finish

**Hasil akhir struktur:**
```
Source Packages
└── warnetgamecenter
    ├── config
    ├── dao
    ├── model
    ├── view
    └── WarnetGameCenter.java
```

### ✅ STEP 2.3: Copy File Java yang Sudah Dibuat

**Lokasi file yang sudah dibuat di folder project ini:**

**A. Config (1 file)**
- Copy `src/warnetgamecenter/config/DatabaseConnection.java`
- Paste ke package `warnetgamecenter.config` di NetBeans

**Cara paste di NetBeans:**
1. Buka file `DatabaseConnection.java` di text editor
2. Copy semua isinya (Ctrl+A, Ctrl+C)
3. Di NetBeans, klik kanan package `warnetgamecenter.config`
4. New → **Java Class**
5. Class Name: `DatabaseConnection`
6. Finish
7. Delete semua isi file yang ter-generate
8. Paste kode yang sudah dicopy (Ctrl+V)
9. Save (Ctrl+S)

**B. Model (4 files)**
Ulangi cara di atas untuk:
- `User.java` → paste ke `warnetgamecenter.model`
- `Member.java` → paste ke `warnetgamecenter.model`
- `Paket.java` → paste ke `warnetgamecenter.model`
- `Sesi.java` → paste ke `warnetgamecenter.model`

**C. DAO (4 files)**
Ulangi untuk:
- `UserDAO.java` → paste ke `warnetgamecenter.dao`
- `MemberDAO.java` → paste ke `warnetgamecenter.dao`
- `PaketDAO.java` → paste ke `warnetgamecenter.dao`
- `SesiDAO.java` → paste ke `warnetgamecenter.dao`

**D. Main Class (1 file)**
- Replace isi `WarnetGameCenter.java` dengan file yang sudah dibuat

**Total: 10 file Java sudah dicopy!**

### ✅ STEP 2.4: Tambahkan MySQL Connector ke Library

1. Di **Projects** window, cari node **Libraries**
2. Klik kanan pada **Libraries**
3. Pilih **Add JAR/Folder**
4. Browse ke file `mysql-connector-j-8.3.0.jar` yang sudah didownload
5. Klik **Open**

**Verifikasi:**
- Di node **Libraries**, harus muncul `mysql-connector-j-8.3.0.jar`

### ✅ STEP 2.5: Konfigurasi Database Connection

1. Buka file `DatabaseConnection.java` di NetBeans
2. Cari baris:
```java
private static final String USER = "root";
private static final String PASSWORD = "";
```

3. Sesuaikan dengan MySQL Anda:
- Jika pakai **XAMPP**: biasanya `USER = "root"`, `PASSWORD = ""`
- Jika pakai **Laragon**: biasanya `USER = "root"`, `PASSWORD = ""`
- Jika pakai **MySQL standalone**: sesuaikan dengan user/password Anda

4. Save file (Ctrl+S)

### ✅ STEP 2.6: Test Compile

1. Klik kanan pada project **WarnetGameCenter**
2. Pilih **Clean and Build** (atau tekan Shift+F11)
3. Tunggu proses selesai
4. Di **Output** window, harus muncul: **BUILD SUCCESSFUL**

**Jika ada error:**
- Cek apakah semua file sudah dicopy
- Cek apakah package name sudah benar
- Cek apakah mysql-connector-j.jar sudah ditambahkan

---

## 🎯 PHASE 3: BUAT GUI FORMS (2-3 jam)

Ini adalah bagian paling time-consuming karena harus dibuat manual di NetBeans GUI Builder.

### ✅ STEP 3.1: Buat LoginForm

**Referensi lengkap:** Lihat file `CONTOH_LOGINFORM.java.txt`

1. Klik kanan package `warnetgamecenter.view`
2. New → **JFrame Form**
3. Class Name: `LoginForm`
4. Klik **Finish**

**Design GUI (Drag & Drop):**

Dari **Palette** window (kanan atas), drag komponen berikut:

**A. Panel utama:**
- Drag **JPanel** ke form
- Set Variable Name: `panelLogin`
- Set Border: TitledBorder, text: "Login"

**B. Label judul:**
- Drag **JLabel**
- Text: "🎮 WARNET GAME CENTER"
- Font: Bold, 24pt
- Variable Name: `lblJudul`

**C. Label subjudul:**
- Drag **JLabel**
- Text: "Sistem Manajemen Warnet"
- Font: Plain, 14pt
- Variable Name: `lblSubjudul`

**D. Username section:**
- Drag **JLabel** → Text: "Username:", Variable Name: `lblUsername`
- Drag **JTextField** → Variable Name: `txtUsername`

**E. Password section:**
- Drag **JLabel** → Text: "Password:", Variable Name: `lblPassword`
- Drag **JPasswordField** → Variable Name: `txtPassword`

**F. Buttons:**
- Drag **JButton** → Text: "Login", Variable Name: `btnLogin`
- Drag **JButton** → Text: "Batal", Variable Name: `btnBatal`

**Set Form Properties:**
- Klik area kosong form
- Properties → title: "Login - Warnet Game Center"
- Properties → defaultCloseOperation: EXIT_ON_CLOSE
- Properties → resizable: false

**Tambahkan Event Handler:**

1. **btnLogin - ActionPerformed:**
   - Klik kanan `btnLogin` di Design View
   - Events → Action → actionPerformed
   - Copy kode dari file `CONTOH_LOGINFORM.java.txt`

2. **btnBatal - ActionPerformed:**
   - Klik kanan `btnBatal`
   - Events → Action → actionPerformed
   - Copy kode dari file `CONTOH_LOGINFORM.java.txt`

3. **Form - WindowOpened:**
   - Klik area kosong form
   - Properties → Events → windowOpened
   - Copy kode dari file `CONTOH_LOGINFORM.java.txt`

**Tambahkan Import:**
Klik tab **Source** di atas form, tambahkan di bagian atas:
```java
import warnetgamecenter.dao.UserDAO;
import warnetgamecenter.model.User;
import javax.swing.JOptionPane;
```

**Save:** Ctrl+S

### ✅ STEP 3.2: Buat MenuUtama

1. Klik kanan package `warnetgamecenter.view`
2. New → **JFrame Form**
3. Class Name: `MenuUtama`
4. Finish

**Design GUI:**

- Drag **JLabel** → lblWelcome → "Selamat Datang"
- Drag **JButton** → btnMember → "📋 Data Member"
- Drag **JButton** → btnPaket → "📦 Data Paket"
- Drag **JButton** → btnSesi → "🎮 Data Sesi"
- Drag **JButton** → btnLaporan → "📊 Laporan"
- Drag **JButton** → btnLogout → "🚪 Logout"

**Tambahkan Constructor Custom:**

Klik tab **Source**, setelah `public class MenuUtama extends javax.swing.JFrame {`, tambahkan:

```java
private User currentUser;

public MenuUtama(User user) {
    initComponents();
    this.currentUser = user;
    setLocationRelativeTo(null);
    lblWelcome.setText("Selamat Datang, " + user.getNamaLengkap() + " (" + user.getLevel() + ")");
}
```

**Event Handlers:**

Untuk setiap button, buat event actionPerformed:

```java
// btnMember
private void btnMemberActionPerformed(java.awt.event.ActionEvent evt) {
    new MemberForm().setVisible(true);
}

// btnPaket
private void btnPaketActionPerformed(java.awt.event.ActionEvent evt) {
    new PaketForm().setVisible(true);
}

// btnSesi
private void btnSesiActionPerformed(java.awt.event.ActionEvent evt) {
    new SesiForm().setVisible(true);
}

// btnLaporan
private void btnLaporanActionPerformed(java.awt.event.ActionEvent evt) {
    new LaporanForm().setVisible(true);
}

// btnLogout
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

### ✅ STEP 3.3: Buat MemberForm

**Referensi lengkap:** Lihat file `PANDUAN_GUI_FORMS.md` section "Form 3"

1. Klik kanan `warnetgamecenter.view`
2. New → **JFrame Form**
3. Class Name: `MemberForm`
4. Finish

**Design GUI:**

**Panel Input (atas):**
- txtNoMember, txtNama, txtAlamat, txtTelepon, txtTanggalDaftar
- cmbStatus (JComboBox dengan items: "aktif", "nonaktif")

**Panel Button (tengah):**
- btnTambah, btnUbah, btnHapus, btnBatal
- txtCari, btnCari

**Panel Tabel (bawah):**
- JScrollPane dengan JTable (tblMember)

**Tambahkan Method Helper dan Event Handler:**
- Lihat lengkap di `PANDUAN_GUI_FORMS.md`

### ✅ STEP 3.4: Buat PaketForm

Struktur mirip dengan MemberForm, tapi dengan field:
- txtKodePaket, txtNamaPaket, txtDurasi, txtHarga, txtDeskripsi

### ✅ STEP 3.5: Buat SesiForm

Struktur mirip dengan MemberForm, tambahan:
- cmbMember (JComboBox - load dari database)
- cmbPaket (JComboBox - load dari database)
- Auto-fill nama member, nama paket, durasi, biaya

### ✅ STEP 3.6: Buat LaporanForm

Komponen:
- JTable untuk tampilkan data
- JButton untuk pilih jenis laporan
- JButton untuk print

---

## 🎯 PHASE 4: TESTING & DEBUGGING (30 menit)

### ✅ STEP 4.1: Build Project

1. Klik kanan project **WarnetGameCenter**
2. **Clean and Build**
3. Pastikan: **BUILD SUCCESSFUL**

### ✅ STEP 4.2: Run Project

1. Tekan **F6** atau klik Run Project
2. Tunggu aplikasi start

**Expected Output di Console:**
```
=================================
🎮 WARNET GAME CENTER SYSTEM
=================================
Memulai aplikasi...
Testing koneksi database...
✅ Koneksi database berhasil!
✅ Sistem siap digunakan!
=================================
```

3. Form LoginForm harus muncul

### ✅ STEP 4.3: Test Login

1. Username: `admin`
2. Password: `admin123`
3. Klik **Login**

**Expected:**
- Muncul dialog: "Login berhasil! Selamat datang, Administrator"
- Form MenuUtama terbuka
- Form LoginForm tertutup

### ✅ STEP 4.4: Test CRUD Member

1. Dari MenuUtama, klik **Data Member**
2. Form MemberForm terbuka
3. Tabel harus menampilkan data sample

**Test Tambah:**
- Klik **Tambah**
- Isi semua field
- Klik **Simpan**
- Data harus muncul di tabel

**Test Ubah:**
- Klik salah satu row di tabel
- Data ter-isi ke form
- Edit data
- Klik **Ubah**
- Data di tabel harus berubah

**Test Hapus:**
- Klik row yang ingin dihapus
- Klik **Hapus**
- Muncul konfirmasi
- Klik **Yes**
- Data hilang dari tabel

**Test Cari:**
- Ketik keyword di field pencarian
- Klik **Cari**
- Tabel menampilkan hasil pencarian

### ✅ STEP 4.5: Test Modul Lainnya

Ulangi test untuk:
- Modul Paket
- Modul Sesi
- Modul Laporan

---

## 🎯 PHASE 5: FINALISASI (15 menit)

### ✅ STEP 5.1: Screenshot Aplikasi

Ambil screenshot untuk setiap form:
1. LoginForm
2. MenuUtama
3. MemberForm (dengan data)
4. PaketForm (dengan data)
5. SesiForm (dengan data)
6. LaporanForm

### ✅ STEP 5.2: Update README

Buka file `README.md`, update:
- **Nama**: [Nama Lengkap Anda]
- **NIM**: [NIM Anda]
- **Kelas**: [Kelas Anda]
- **Dosen**: [Nama Dosen]

### ✅ STEP 5.3: Test Keseluruhan

Jalankan full test dari awal:
1. Close aplikasi
2. Run ulang
3. Test semua flow: Login → Menu → CRUD → Laporan → Logout

### ✅ STEP 5.4: Backup Project

1. Close NetBeans
2. Copy folder project ke tempat aman
3. Atau push ke GitHub/GitLab

---

## ✅ CHECKLIST AKHIR

Sebelum dikumpulkan, pastikan:

- [ ] Database `db_warnet` sudah dibuat dan ada data sample
- [ ] Semua 10 file Java backend sudah ada dan bisa di-compile
- [ ] Semua 6 file GUI Form sudah dibuat dan bisa dibuka
- [ ] `mysql-connector-j.jar` sudah ditambahkan ke Libraries
- [ ] `DatabaseConnection.java` sudah dikonfigurasi dengan benar
- [ ] Project bisa di-build tanpa error
- [ ] Login berfungsi dengan username: admin, password: admin123
- [ ] CRUD berfungsi di semua modul (Member, Paket, Sesi)
- [ ] Fitur pencarian berfungsi
- [ ] Laporan bisa ditampilkan
- [ ] Tidak ada error saat running
- [ ] Screenshot semua form sudah diambil
- [ ] README.md sudah diupdate dengan data pribadi
- [ ] Kode sudah rapi dan ada komentar

---

## 🎓 TIPS SUKSES

1. **Jangan Skip Step**
   - Ikuti step-by-step, jangan loncat-loncat
   - Test setiap step sebelum lanjut

2. **Save Frequently**
   - Save file setiap kali selesai edit (Ctrl+S)
   - Build project berkala untuk cek error

3. **Baca Error Message**
   - Jika ada error, baca pesan error dengan teliti
   - Cari solusi di `PANDUAN_NETBEANS.md` bagian Troubleshooting

4. **Manfaatkan Resources**
   - `PANDUAN_NETBEANS.md` → Setup project
   - `PANDUAN_GUI_FORMS.md` → Buat form GUI
   - `CONTOH_LOGINFORM.java.txt` → Contoh kode lengkap
   - `RINGKASAN_PROJECT.md` → Overview project

5. **Jangan Takut Eksperimen**
   - Coba-coba design GUI sampai bagus
   - Tambahkan warna, border, icon untuk UI lebih menarik

6. **Backup Regularly**
   - Copy project ke USB/cloud setiap selesai major step

---

## 🏆 SELAMAT!

Jika Anda sampai di sini dan semua checklist sudah ✅, maka:

🎉 **PROJECT WARNET GAME CENTER ANDA SUDAH SELESAI!**

Project ini sudah memenuhi **SEMUA** ketentuan UAS dan siap untuk:
- Dikumpulkan sebagai Tugas Akhir
- Dipresentasikan di depan kelas/dosen
- Mendapatkan nilai sempurna!

**Good luck dan semoga sukses! 🚀✨**

---

_Last Updated: June 18, 2026_
