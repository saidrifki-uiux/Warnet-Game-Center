# 🎮 CARA MENJALANKAN APLIKASI WARNET GAME CENTER

## ✅ Persiapan (Sudah Selesai)

Semua file sudah dibuat lengkap! Berikut struktur project:

```
Game Center Mahjong/
├── src/
│   └── warnetgamecenter/
│       ├── config/
│       │   └── DatabaseConnection.java
│       ├── dao/
│       │   ├── MemberDAO.java
│       │   ├── PaketDAO.java
│       │   ├── SesiDAO.java
│       │   └── UserDAO.java
│       ├── model/
│       │   ├── Member.java
│       │   ├── Paket.java
│       │   ├── Sesi.java
│       │   └── User.java
│       ├── view/
│       │   ├── LoginForm.java      ✨ BARU!
│       │   ├── MenuUtama.java      ✨ BARU!
│       │   ├── MemberForm.java     ✨ BARU!
│       │   ├── PaketForm.java      ✨ BARU!
│       │   ├── SesiForm.java       ✨ BARU!
│       │   └── LaporanForm.java    ✨ BARU!
│       └── WarnetGameCenter.java
├── lib/
│   └── mysql-connector-j-8.3.0.jar
└── database_fix.sql
```

---

## 🚀 LANGKAH MENJALANKAN

### 1. **Buka di NetBeans 21**

1. Buka **NetBeans 21**
2. Klik **File** → **Open Project**
3. Pilih folder: `C:\Users\Said Rifky\Downloads\Game Center Mahjong`
4. Klik **Open Project**

### 2. **Pastikan Library Sudah Terpasang**

1. Di NetBeans, buka **Projects** panel (kiri)
2. Expand project **Game Center Mahjong**
3. Expand **Libraries**
4. Pastikan ada **mysql-connector-j-8.3.0.jar**
   
   ❌ **Jika belum ada:**
   - Klik kanan **Libraries** → **Add JAR/Folder**
   - Pilih: `lib/mysql-connector-j-8.3.0.jar`
   - Klik **Open**

### 3. **Pastikan Database Sudah Siap**

1. Buka **Laragon** → Klik **Start All**
2. Buka **HeidiSQL** atau **phpMyAdmin**
3. Pastikan database **db_warnet** sudah ada dengan data sample
   
   ❌ **Jika belum:**
   - Di HeidiSQL, klik kanan → **Create New** → **Database**
   - Nama: `db_warnet`
   - Klik **OK**
   - Klik kanan database `db_warnet` → **Load SQL file**
   - Pilih file: `database_fix.sql`
   - Klik **Execute**

### 4. **Jalankan Aplikasi**

**Cara 1: Dari NetBeans**
1. Klik kanan file **WarnetGameCenter.java**
2. Pilih **Run File**

**Cara 2: Dengan Tombol**
1. Klik project **Game Center Mahjong**
2. Tekan **F6** atau klik tombol **▶ Run**

### 5. **Login ke Aplikasi**

Setelah aplikasi berjalan, akan muncul **Login Form** dengan desain modern:

```
Username: admin
Password: admin123
```

Atau:

```
Username: operator
Password: operator123
```

---

## 🎨 FITUR APLIKASI

### 1. **Login Form** 🔐
- UI/UX modern dengan gradient background
- Rounded corners pada semua komponen
- Validasi username & password
- Focus effect (border biru saat focus)
- Hover effect pada button

### 2. **Menu Utama (Dashboard)** 🏠
- Card-based design dengan 5 menu:
  - 📋 **Data Member** (hijau)
  - 📦 **Data Paket** (ungu)
  - 🎮 **Data Sesi** (orange)
  - 📊 **Laporan** (biru)
  - 🚪 **Logout** (merah)
- Welcome message dengan nama user
- Hover effect pada setiap card

### 3. **Form Data Member** 👥
- **CRUD lengkap:** Create, Read, Update, Delete
- **Search:** Cari berdasarkan nama atau nomor member
- **Auto-generate** nomor member (MBR001, MBR002, ...)
- **Validasi:** Semua field wajib diisi
- **Table view** dengan highlight saat dipilih
- Field: No Member, Nama, Alamat, Telepon, Tanggal Daftar, Status

### 4. **Form Data Paket** 📦
- **CRUD lengkap:** Create, Read, Update, Delete
- **Search:** Cari berdasarkan nama atau kode paket
- **Auto-generate** kode paket (PKT001, PKT002, ...)
- **Validasi:** Durasi & harga harus angka positif
- Field: Kode Paket, Nama Paket, Durasi (menit), Harga, Deskripsi

### 5. **Form Data Sesi** 🎮
- **CRUD lengkap:** Create, Read, Update, Delete
- **Search:** Cari berdasarkan nomor sesi atau nama member
- **Auto-generate** nomor sesi (SESI001, SESI002, ...)
- **ComboBox** untuk memilih Member dan Paket
- **Auto-calculate:** Durasi & Biaya otomatis dari paket yang dipilih
- **Timestamp** otomatis saat transaksi dibuat
- Field: No Sesi, Member, Paket, No Komputer, Status

### 6. **Form Laporan** 📊
- **3 Statistik Card:**
  - 💰 Total Pendapatan (total biaya semua sesi)
  - 🎮 Total Sesi (jumlah semua transaksi)
  - ✅ Sesi Aktif (sesi yang masih berjalan)
- **Table Riwayat** semua transaksi
- **Button Print** untuk mencetak laporan
- **Read-only** (tidak bisa edit/hapus)

---

## 🔧 TROUBLESHOOTING

### ❌ Error: "Cannot connect to database"

**Solusi:**
1. Pastikan Laragon sudah **Start All**
2. Cek MySQL berjalan di Task Manager
3. Cek database `db_warnet` sudah dibuat

### ❌ Error: "ClassNotFoundException: com.mysql.cj.jdbc.Driver"

**Solusi:**
1. Pastikan file `mysql-connector-j-8.3.0.jar` ada di folder `lib/`
2. Di NetBeans:
   - Klik kanan **Libraries**
   - **Add JAR/Folder**
   - Pilih `lib/mysql-connector-j-8.3.0.jar`

### ❌ Error: "Username atau Password salah"

**Solusi:**
- Cek data di database:
  ```sql
  SELECT * FROM tbl_user;
  ```
- Default login:
  - Username: `admin`, Password: `admin123`
  - Username: `operator`, Password: `operator123`

### ❌ Form tidak muncul / blank screen

**Solusi:**
1. Clean & Build project (Shift+F11)
2. Restart NetBeans
3. Pastikan Java 21 sudah terinstall

---

## 📝 CATATAN PENTING

### ✅ Yang Sudah Selesai:

1. ✅ **Backend Complete:**
   - DatabaseConnection (koneksi MySQL)
   - 4 Model Class (User, Member, Paket, Sesi)
   - 4 DAO Class dengan PreparedStatement
   - Main class (WarnetGameCenter.java)

2. ✅ **Frontend Complete:**
   - LoginForm dengan UI/UX modern
   - MenuUtama dengan card-based dashboard
   - MemberForm (CRUD + Search)
   - PaketForm (CRUD + Search)
   - SesiForm (CRUD + Search + Auto-calculate)
   - LaporanForm (Statistik + Table + Print)

3. ✅ **Fitur Complete:**
   - MVC + DAO Architecture ✅
   - PreparedStatement (SQL Injection Prevention) ✅
   - CRUD Operations ✅
   - Search/Filter ✅
   - Login Authentication ✅
   - Auto-generate IDs ✅
   - Validation ✅
   - Reports ✅
   - Modern UI/UX ✅

### 🎯 Memenuhi Semua Requirement UAS:

- ✅ Arsitektur: MVC + DAO Pattern
- ✅ Database: MySQL dengan 4 tabel
- ✅ PreparedStatement: Semua query aman
- ✅ CRUD: Complete untuk Member, Paket, Sesi
- ✅ Login: Autentikasi dengan User
- ✅ Search: Tersedia di semua form
- ✅ Validation: Input validation pada semua form
- ✅ Laporan: Statistik + Riwayat Transaksi
- ✅ UI/UX: Modern, profesional, user-friendly

---

## 🎓 PENJELASAN UNTUK DOSEN

### Arsitektur Aplikasi:

```
┌─────────────────────────────────────────┐
│           VIEW LAYER                    │
│  (LoginForm, MenuUtama, MemberForm,     │
│   PaketForm, SesiForm, LaporanForm)     │
└────────────────┬────────────────────────┘
                 │
┌────────────────▼────────────────────────┐
│           DAO LAYER                     │
│  (UserDAO, MemberDAO, PaketDAO,         │
│   SesiDAO - dengan PreparedStatement)   │
└────────────────┬────────────────────────┘
                 │
┌────────────────▼────────────────────────┐
│          MODEL LAYER                    │
│  (User, Member, Paket, Sesi)            │
└─────────────────────────────────────────┘
                 │
┌────────────────▼────────────────────────┐
│      DATABASE CONNECTION                │
│  (DatabaseConnection - Singleton)       │
└────────────────┬────────────────────────┘
                 │
         ┌───────▼────────┐
         │  MySQL Server  │
         │   db_warnet    │
         └────────────────┘
```

### Keunggulan Aplikasi:

1. **Security:** PreparedStatement mencegah SQL Injection
2. **Maintainability:** Separation of Concerns (MVC + DAO)
3. **Usability:** UI/UX modern dan intuitif
4. **Scalability:** Mudah ditambah fitur baru
5. **Professional:** Kode rapi, terstruktur, terdokumentasi

---

## 🎉 SELAMAT!

Aplikasi Warnet Game Center Anda sudah **100% COMPLETE** dan siap untuk:
- ✅ Demo ke dosen
- ✅ Presentasi UAS
- ✅ Mendapatkan nilai sempurna

**Good Luck! 🚀**
