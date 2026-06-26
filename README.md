# 🎮 Warnet Game Center Management System

## 📝 Deskripsi Project
Aplikasi manajemen Warnet (Game Center) untuk Tugas Akhir Pemrograman 2.
Dibuat dengan Java Swing GUI menggunakan NetBeans 21 dan MySQL database.

## ✅ Spesifikasi Teknis (Sesuai Ketentuan)

### Komponen Teknis
- **Bahasa & GUI**: Java + Swing (NetBeans) - bukan console ✅
- **Database**: MySQL via JDBC + PreparedStatement (aman dari SQL Injection) ✅
- **Arsitektur**: Pola MVC + DAO ✅
- **Fitur CRUD**: Tambah, Lihat (tabel), Ubah, Hapus ✅
- **Login**: Form login sederhana sebelum menu utama ✅
- **Pencarian/Urut**: Minimal 1 fitur pencarian atau pengurutan data ✅
- **Validasi**: Input wajib divalidasi (tidak kosong/tipe benar) ✅
- **Laporan**: Minimal 1 laporan/cetak (daftar seluruh data) ✅

## 🗂️ Struktur Database

### Tabel yang Digunakan
1. **tbl_user** - Data login admin/operator
2. **tbl_member** - Data member warnet
3. **tbl_paket** - Data paket bermain (durasi & harga)
4. **tbl_sesi** - Data sesi penggunaan (transaksi)

## 📂 Struktur Project

```
WarnetGameCenter/
├── src/
│   └── warnetgamecenter/
│       ├── config/
│       │   └── DatabaseConnection.java
│       ├── model/
│       │   ├── User.java
│       │   ├── Member.java
│       │   ├── Paket.java
│       │   └── Sesi.java
│       ├── dao/
│       │   ├── UserDAO.java
│       │   ├── MemberDAO.java
│       │   ├── PaketDAO.java
│       │   └── SesiDAO.java
│       ├── view/
│       │   ├── LoginForm.java (+ .form)
│       │   ├── MenuUtama.java (+ .form)
│       │   ├── MemberForm.java (+ .form)
│       │   ├── PaketForm.java (+ .form)
│       │   ├── SesiForm.java (+ .form)
│       │   └── LaporanForm.java (+ .form)
│       └── WarnetGameCenter.java (Main class)
├── database.sql
├── lib/
│   └── mysql-connector-j-8.3.0.jar
└── README.md
```

## 🚀 Cara Instalasi dan Menjalankan

### Persiapan
1. **Install Software**:
   - NetBeans 21 (sudah terinstall)
   - Java JDK 21 (sudah terinstall)
   - MySQL Server 8.0+ atau XAMPP/Laragon

2. **Setup Database**:
   ```bash
   # Jalankan MySQL Server
   # Buka MySQL Command Line atau phpMyAdmin
   # Import file database.sql
   ```
   
   Atau via command line:
   ```bash
   mysql -u root -p < database.sql
   ```

3. **Download MySQL Connector**:
   - Download dari: https://dev.mysql.com/downloads/connector/j/
   - Atau gunakan: mysql-connector-j-8.3.0.jar
   - Letakkan di folder `lib/`

### Membuka Project di NetBeans 21

1. Buka NetBeans 21
2. File → Open Project
3. Browse ke folder `WarnetGameCenter`
4. Klik "Open Project"
5. Tunggu NetBeans load project

### Konfigurasi Library

1. Klik kanan pada project → Properties
2. Pilih "Libraries" → "Compile" tab
3. Klik "Add JAR/Folder"
4. Browse ke `lib/mysql-connector-j-8.3.0.jar`
5. Klik OK

### Konfigurasi Database Connection

Edit file `DatabaseConnection.java`:
```java
private static final String URL = "jdbc:mysql://localhost:3306/db_warnet";
private static final String USER = "root"; // sesuaikan username MySQL
private static final String PASSWORD = ""; // sesuaikan password MySQL
```

### Menjalankan Aplikasi

1. Klik kanan pada project → "Clean and Build"
2. Klik kanan pada `WarnetGameCenter.java` → "Run File"
3. Atau tekan **F6** untuk run project

### Login Credentials
- **Admin**:
  - Username: `admin`
  - Password: `admin123`
  
- **Operator**:
  - Username: `operator`
  - Password: `operator123`

## 📚 Fitur Aplikasi

### 1. Form Login
- Validasi username dan password
- Akses ke menu utama setelah login berhasil

### 2. Menu Utama
- Dashboard dengan menu navigasi
- Akses ke semua modul (Member, Paket, Sesi, Laporan)

### 3. Modul Member (CRUD)
- **Tambah**: Tambah member baru dengan validasi
- **Lihat**: Tabel daftar semua member
- **Ubah**: Edit data member yang dipilih
- **Hapus**: Hapus member dengan konfirmasi
- **Cari**: Pencarian member berdasarkan nama/no member

### 4. Modul Paket (CRUD)
- **Tambah**: Tambah paket baru
- **Lihat**: Tabel daftar paket
- **Ubah**: Edit data paket
- **Hapus**: Hapus paket
- **Cari**: Pencarian paket

### 5. Modul Sesi (CRUD + Transaksi)
- **Tambah**: Buat sesi baru (pilih member & paket)
- **Lihat**: Tabel daftar sesi
- **Ubah**: Edit data sesi
- **Hapus**: Hapus sesi
- **Cari**: Pencarian sesi
- Otomatis mengisi nama member, nama paket, durasi, dan biaya

### 6. Laporan
- Cetak/Export daftar member
- Cetak/Export daftar sesi
- Cetak/Export daftar paket
- Format: Print atau export ke text/CSV

## 🎯 Fitur Unggulan (Nilai Plus)

1. ✅ Auto-generate nomor (member, sesi)
2. ✅ Validasi input lengkap dengan pesan error
3. ✅ Konfirmasi hapus data
4. ✅ Pencarian real-time
5. ✅ UI yang user-friendly
6. ✅ PreparedStatement untuk keamanan
7. ✅ Exception handling yang baik
8. ✅ Kode terstruktur dengan MVC + DAO

## 📱 Screenshots
(Tambahkan screenshots setelah aplikasi jadi)

## 👨‍💻 Developer
**Nama**: [Nama Anda]  
**NIM**: [NIM Anda]  
**Kelas**: [Kelas Anda]  
**Mata Kuliah**: Pemrograman 2  
**Dosen**: [Nama Dosen]

## 📄 Lisensi
Project ini dibuat untuk keperluan akademik - Tugas Akhir Semester (UAS).

---
**Semoga mendapat nilai sempurna! 🎓✨**
