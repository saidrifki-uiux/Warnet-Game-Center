# 📘 Panduan Lengkap Membuat Project di NetBeans 21

## 🎯 Tujuan
Membuat project Warnet Game Center dari awal di NetBeans 21 dengan struktur yang benar, sehingga semua file .java dan .form dapat digunakan.

---

## 📋 STEP 1: Persiapan Awal

### 1.1 Install Software yang Diperlukan
- ✅ NetBeans 21 (sudah terinstall)
- ✅ Java JDK 21 (sudah terinstall)
- ✅ MySQL Server (XAMPP/Laragon/MySQL standalone)
- ✅ MySQL Connector/J (Download di: https://dev.mysql.com/downloads/connector/j/)

### 1.2 Download MySQL Connector
1. Buka: https://dev.mysql.com/downloads/connector/j/
2. Pilih: **Platform Independent** (ZIP Archive)
3. Download dan extract
4. Ambil file: `mysql-connector-j-8.3.0.jar`

---

## 📋 STEP 2: Setup Database

### 2.1 Jalankan MySQL Server
- **Jika pakai XAMPP**: Start Apache dan MySQL dari Control Panel
- **Jika pakai Laragon**: Start All
- **Jika standalone**: Pastikan MySQL service berjalan

### 2.2 Import Database
1. Buka **phpMyAdmin** (http://localhost/phpmyadmin)
2. Atau buka **MySQL Command Line**
3. Import file `database.sql` yang sudah dibuat

**Cara via phpMyAdmin:**
- Klik "New" untuk buat database baru
- Nama database: `db_warnet`
- Klik tab "Import"
- Choose file: pilih `database.sql`
- Klik "Go"

**Cara via Command Line:**
```bash
mysql -u root -p
# Masukkan password jika ada
source C:/path/to/database.sql
```

### 2.3 Verifikasi Database
Pastikan ada tabel:
- `tbl_user`
- `tbl_member`
- `tbl_paket`
- `tbl_sesi`

---

## 📋 STEP 3: Buat Project Baru di NetBeans

### 3.1 Buat New Project
1. Buka **NetBeans 21**
2. File → **New Project** (atau Ctrl+Shift+N)
3. Pilih:
   - Categories: **Java with Ant**
   - Projects: **Java Application**
4. Klik **Next**

### 3.2 Konfigurasi Project
- **Project Name**: `WarnetGameCenter`
- **Project Location**: Pilih folder yang diinginkan
- **Create Main Class**: ✅ Centang
- **Main Class**: `warnetgamecenter.WarnetGameCenter`
4. Klik **Finish**

### 3.3 Struktur Project yang Terbentuk
```
WarnetGameCenter/
├── src/
│   └── warnetgamecenter/
│       └── WarnetGameCenter.java (otomatis dibuat)
├── build/
├── dist/
├── nbproject/
└── build.xml
```

---

## 📋 STEP 4: Tambahkan MySQL Connector ke Library

### 4.1 Cara 1: Via Project Properties
1. Klik kanan pada project **WarnetGameCenter**
2. Pilih **Properties**
3. Di menu kiri, pilih **Libraries**
4. Klik tab **Compile** (atau **Classpath**)
5. Klik tombol **Add JAR/Folder**
6. Browse ke file `mysql-connector-j-8.3.0.jar`
7. Klik **Open**
8. Klik **OK**

### 4.2 Cara 2: Via Libraries Node
1. Di Project Explorer, expand project
2. Klik kanan pada **Libraries**
3. Pilih **Add JAR/Folder**
4. Browse ke file `mysql-connector-j-8.3.0.jar`
5. Klik **Open**

### 4.3 Verifikasi
- Pastikan di node **Libraries** ada `mysql-connector-j-8.3.0.jar`

---

## 📋 STEP 5: Buat Package Structure

### 5.1 Buat Package untuk Config
1. Klik kanan pada **warnetgamecenter** (package utama)
2. New → **Java Package**
3. Package Name: `warnetgamecenter.config`
4. Klik **Finish**

### 5.2 Buat Package untuk Model
1. Klik kanan pada **warnetgamecenter**
2. New → **Java Package**
3. Package Name: `warnetgamecenter.model`
4. Klik **Finish**

### 5.3 Buat Package untuk DAO
1. Klik kanan pada **warnetgamecenter**
2. New → **Java Package**
3. Package Name: `warnetgamecenter.dao`
4. Klik **Finish**

### 5.4 Buat Package untuk View
1. Klik kanan pada **warnetgamecenter**
2. New → **Java Package**
3. Package Name: `warnetgamecenter.view`
4. Klik **Finish**

### 5.5 Hasil Struktur Package
```
warnetgamecenter/
├── config/
├── model/
├── dao/
├── view/
└── WarnetGameCenter.java
```

---

## 📋 STEP 6: Copy File Java yang Sudah Dibuat

### 6.1 Copy File Config
Copy file yang sudah dibuat ke package `config`:
- `DatabaseConnection.java` → `src/warnetgamecenter/config/`

### 6.2 Copy File Model
Copy file yang sudah dibuat ke package `model`:
- `User.java` → `src/warnetgamecenter/model/`
- `Member.java` → `src/warnetgamecenter/model/`
- `Paket.java` → `src/warnetgamecenter/model/`
- `Sesi.java` → `src/warnetgamecenter/model/`

### 6.3 Copy File DAO
Copy file yang sudah dibuat ke package `dao`:
- `UserDAO.java` → `src/warnetgamecenter/dao/`
- (File DAO lainnya akan dibuat di step selanjutnya)

### 6.4 Update Main Class
Replace isi `WarnetGameCenter.java` dengan file yang sudah dibuat.

---

## 📋 STEP 7: Buat Form GUI dengan NetBeans Designer

### 7.1 Buat LoginForm
1. Klik kanan pada package **warnetgamecenter.view**
2. New → **JFrame Form**
3. Class Name: `LoginForm`
4. Package: `warnetgamecenter.view` (sudah terisi otomatis)
5. Klik **Finish**

NetBeans akan membuat 2 file:
- `LoginForm.java` (kode Java)
- `LoginForm.form` (desain GUI)

### 7.2 Desain LoginForm dengan GUI Builder
Sekarang Anda akan melihat **Design View**. Drag & drop komponen:

**Komponen yang diperlukan:**
- 2 x `JLabel` (untuk "Username:" dan "Password:")
- 2 x `JTextField` (txtUsername)
- 1 x `JPasswordField` (txtPassword)
- 2 x `JButton` (btnLogin, btnBatal)
- 1 x `JLabel` (judul aplikasi)

**Layout yang disarankan:**
```
┌─────────────────────────────────┐
│   🎮 WARNET GAME CENTER         │
│   ─────────────────────         │
│                                  │
│   Username: [____________]      │
│   Password: [____________]      │
│                                  │
│   [  Login  ]  [  Batal  ]     │
└─────────────────────────────────┘
```

**Setting Properties (penting!):**
Klik setiap komponen dan set di **Properties**:
- `txtUsername` → Variable Name: `txtUsername`
- `txtPassword` → Variable Name: `txtPassword`
- `btnLogin` → Variable Name: `btnLogin`, Text: "Login"
- `btnBatal` → Variable Name: `btnBatal`, Text: "Batal"

### 7.3 Tambahkan Event Handler
1. Klik kanan pada **btnLogin** di Design View
2. Events → Action → **actionPerformed**
3. NetBeans akan generate method `btnLoginActionPerformed()`
4. Isi dengan kode login (lihat contoh kode di bawah)

### 7.4 Ulangi untuk Form Lainnya
Buat form berikut dengan cara yang sama:
- `MenuUtama.java` (JFrame Form)
- `MemberForm.java` (JFrame Form)
- `PaketForm.java` (JFrame Form)
- `SesiForm.java` (JFrame Form)
- `LaporanForm.java` (JFrame Form)

---

## 📋 STEP 8: Konfigurasi Database Connection

### 8.1 Edit DatabaseConnection.java
1. Buka file `src/warnetgamecenter/config/DatabaseConnection.java`
2. Sesuaikan konfigurasi database Anda:

```java
private static final String URL = "jdbc:mysql://localhost:3306/db_warnet";
private static final String USER = "root"; // ← GANTI sesuai MySQL username Anda
private static final String PASSWORD = ""; // ← GANTI sesuai MySQL password Anda
```

**Contoh:**
- Jika pakai XAMPP: biasanya user=`root`, password=`` (kosong)
- Jika pakai Laragon: biasanya user=`root`, password=`` (kosong)
- Jika pakai MySQL standalone: sesuaikan dengan setting Anda

---

## 📋 STEP 9: Build dan Run Project

### 9.1 Clean and Build
1. Klik kanan pada project **WarnetGameCenter**
2. Pilih **Clean and Build**
3. Tunggu sampai selesai (lihat Output window)
4. Pastikan: **BUILD SUCCESSFUL**

### 9.2 Run Project
1. Klik kanan pada project **WarnetGameCenter**
2. Pilih **Run**
3. Atau tekan **F6**

### 9.3 Cek Output
Di **Output window** harus muncul:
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

Dan form **LoginForm** harus muncul!

---

## 📋 STEP 10: Test Aplikasi

### 10.1 Test Login
Gunakan kredensial default:
- Username: `admin`
- Password: `admin123`

### 10.2 Test CRUD
Setelah login berhasil, test semua fitur:
- ✅ Tambah data member baru
- ✅ Lihat data di tabel
- ✅ Edit data yang sudah ada
- ✅ Hapus data
- ✅ Cari data

---

## 🎯 STEP 11: Tips untuk Nilai Sempurna

### 11.1 Pastikan Semua Fitur Berfungsi
- ✅ Form login dengan validasi
- ✅ CRUD lengkap (Create, Read, Update, Delete)
- ✅ Minimal 1 fitur pencarian
- ✅ Validasi input (tidak boleh kosong, tipe data benar)
- ✅ Konfirmasi sebelum hapus data
- ✅ Laporan/cetak data

### 11.2 Kode yang Rapi
- ✅ Gunakan naming convention yang benar
- ✅ Tambahkan komentar pada kode penting
- ✅ Indentasi yang rapi
- ✅ Tidak ada kode yang di-comment berlebihan

### 11.3 UI yang Menarik
- ✅ Layout yang rapi dan teratur
- ✅ Label yang jelas dan informatif
- ✅ Warna yang enak dilihat
- ✅ Ukuran form yang proporsional

### 11.4 Error Handling
- ✅ Tampilkan pesan error yang jelas
- ✅ Validasi semua input
- ✅ Tangani exception dengan baik

---

## 🔧 Troubleshooting

### Problem 1: "Driver MySQL tidak ditemukan"
**Solusi:**
- Pastikan `mysql-connector-j.jar` sudah ditambahkan ke Libraries
- Clean and Build ulang project

### Problem 2: "Gagal koneksi database"
**Solusi:**
- Pastikan MySQL Server berjalan
- Cek username dan password di `DatabaseConnection.java`
- Pastikan database `db_warnet` sudah dibuat

### Problem 3: "Table doesn't exist"
**Solusi:**
- Import ulang file `database.sql`
- Cek nama database dan tabel sudah benar

### Problem 4: "Cannot find symbol" saat compile
**Solusi:**
- Pastikan semua import statement ada
- Pastikan package name sudah benar
- Clean and Build ulang

---

## 📚 Referensi

### Dokumentasi
- Java Swing Tutorial: https://docs.oracle.com/javase/tutorial/uiswing/
- MySQL JDBC Tutorial: https://dev.mysql.com/doc/connector-j/en/
- NetBeans Guide: https://netbeans.apache.org/tutorial/

### Video Tutorial (opsional)
Cari di YouTube:
- "Java Swing NetBeans tutorial"
- "CRUD Java MySQL NetBeans"
- "Java Swing form design"

---

## ✅ Checklist Sebelum Dikumpulkan

- [ ] Database sudah dibuat dan ada data sample
- [ ] Semua file .java ada dan bisa di-compile
- [ ] Semua form GUI (.form) ada dan bisa dibuka di NetBeans
- [ ] Login berfungsi dengan baik
- [ ] CRUD berfungsi untuk semua modul (Member, Paket, Sesi)
- [ ] Fitur pencarian berfungsi
- [ ] Validasi input berfungsi
- [ ] Laporan bisa ditampilkan
- [ ] Tidak ada error saat di-run
- [ ] Kode sudah rapi dan ada komentar
- [ ] Screenshot semua form sudah diambil
- [ ] README.md sudah diisi dengan lengkap

---

## 🎓 Semoga Sukses!

Ikuti panduan ini step-by-step, dan Anda akan mendapatkan project yang sempurna untuk nilai UAS!

**Good luck! 🚀**
