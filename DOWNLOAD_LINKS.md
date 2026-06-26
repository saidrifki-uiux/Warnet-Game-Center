# 📥 Download Links dan Resources

## 🔌 MySQL Connector/J (WAJIB!)

### Download MySQL Connector
**Link Resmi:**
https://dev.mysql.com/downloads/connector/j/

**Cara Download:**
1. Buka link di atas
2. Pilih **Platform Independent**
3. Download ZIP Archive
4. Extract file ZIP
5. Ambil file: `mysql-connector-j-8.3.0.jar`

**Alternatif Direct Download (jika tersedia):**
https://dev.mysql.com/get/Downloads/Connector-J/mysql-connector-j-8.3.0.zip

### Lokasi File JAR Setelah Extract:
```
mysql-connector-j-8.3.0/
└── mysql-connector-j-8.3.0.jar  ← Ambil file ini
```

### Cara Meletakkan di Project:
```
WarnetGameCenter/
├── lib/
│   └── mysql-connector-j-8.3.0.jar  ← Letakkan di sini
└── src/
```

---

## 💿 Software yang Diperlukan

### 1. NetBeans 21
✅ Sudah terinstall

**Link Download (jika perlu):**
https://netbeans.apache.org/download/index.html

### 2. Java JDK 21
✅ Sudah terinstall

**Link Download (jika perlu):**
https://www.oracle.com/java/technologies/downloads/#java21

### 3. MySQL Server

**Opsi 1: XAMPP (Recommended untuk Windows)**
- Link: https://www.apachefriends.org/download.html
- Include: Apache, MySQL, PHP, phpMyAdmin
- Size: ~150 MB

**Opsi 2: Laragon (Alternatif untuk Windows)**
- Link: https://laragon.org/download/
- Include: Apache, MySQL, PHP
- Size: ~100 MB
- Lebih ringan dari XAMPP

**Opsi 3: MySQL Standalone**
- Link: https://dev.mysql.com/downloads/mysql/
- Hanya MySQL Server
- Butuh install MySQL Workbench terpisah

---

## 📚 Resources Tambahan

### Tutorial Java Swing
- Official Tutorial: https://docs.oracle.com/javase/tutorial/uiswing/
- NetBeans GUI Builder: https://netbeans.apache.org/tutorial/

### Tutorial JDBC
- Official JDBC Tutorial: https://docs.oracle.com/javase/tutorial/jdbc/
- MySQL JDBC Guide: https://dev.mysql.com/doc/connector-j/en/

### Video Tutorial (YouTube)
Search keyword:
- "Java Swing NetBeans CRUD MySQL"
- "NetBeans GUI Builder Tutorial"
- "Java JDBC PreparedStatement"

---

## 🛠️ Tools Optional (untuk Development)

### 1. Git (Version Control)
- Link: https://git-scm.com/download/win
- Untuk backup dan versioning project

### 2. MySQL Workbench (Database Management)
- Link: https://dev.mysql.com/downloads/workbench/
- Alternatif dari phpMyAdmin
- Lebih powerful untuk manage database

### 3. DBeaver (Universal Database Tool)
- Link: https://dbeaver.io/download/
- Support banyak database
- Free dan open source

---

## 📦 File Project yang Sudah Dibuat

### Struktur File:
```
WarnetGameCenter/
├── database.sql                    ← Import ke MySQL
├── README.md                       ← Dokumentasi project
├── PANDUAN_NETBEANS.md            ← Panduan setup NetBeans
├── PANDUAN_GUI_FORMS.md           ← Panduan buat form GUI
├── DOWNLOAD_LINKS.md              ← File ini
├── lib/
│   └── mysql-connector-j-8.3.0.jar  ← Download dan letakkan di sini
└── src/
    └── warnetgamecenter/
        ├── config/
        │   └── DatabaseConnection.java
        ├── model/
        │   ├── User.java
        │   ├── Member.java
        │   ├── Paket.java
        │   └── Sesi.java
        ├── dao/
        │   ├── UserDAO.java
        │   ├── MemberDAO.java
        │   ├── PaketDAO.java
        │   └── SesiDAO.java
        ├── view/
        │   ├── LoginForm.java (+ .form)  ← Buat di NetBeans GUI Builder
        │   ├── MenuUtama.java (+ .form)  ← Buat di NetBeans GUI Builder
        │   ├── MemberForm.java (+ .form) ← Buat di NetBeans GUI Builder
        │   ├── PaketForm.java (+ .form)  ← Buat di NetBeans GUI Builder
        │   ├── SesiForm.java (+ .form)   ← Buat di NetBeans GUI Builder
        │   └── LaporanForm.java (+ .form) ← Buat di NetBeans GUI Builder
        └── WarnetGameCenter.java
```

---

## 🔍 Verifikasi File

### Cek File yang Sudah Ada:
- [x] database.sql
- [x] README.md
- [x] PANDUAN_NETBEANS.md
- [x] PANDUAN_GUI_FORMS.md
- [x] DatabaseConnection.java
- [x] User.java
- [x] Member.java
- [x] Paket.java
- [x] Sesi.java
- [x] UserDAO.java
- [x] MemberDAO.java
- [x] PaketDAO.java
- [x] SesiDAO.java
- [x] WarnetGameCenter.java

### File yang Perlu Dibuat di NetBeans GUI Builder:
- [ ] LoginForm.java + .form
- [ ] MenuUtama.java + .form
- [ ] MemberForm.java + .form
- [ ] PaketForm.java + .form
- [ ] SesiForm.java + .form
- [ ] LaporanForm.java + .form

### File yang Perlu Didownload:
- [ ] mysql-connector-j-8.3.0.jar

---

## 📞 Support & Help

### Jika Ada Error:
1. Cek **Output window** di NetBeans (Window → Output)
2. Lihat error message di console
3. Baca **Troubleshooting** di PANDUAN_NETBEANS.md

### Common Issues:
| Error | Solution |
|-------|----------|
| Driver not found | Tambahkan mysql-connector-j.jar ke Libraries |
| Connection refused | Start MySQL Server (XAMPP/Laragon) |
| Table doesn't exist | Import database.sql ke MySQL |
| Cannot find symbol | Cek import statement dan package name |

---

## ✅ Quick Start Checklist

1. [ ] Download XAMPP/Laragon
2. [ ] Install dan start MySQL
3. [ ] Import database.sql
4. [ ] Download mysql-connector-j-8.3.0.jar
5. [ ] Buat project baru di NetBeans 21
6. [ ] Copy semua file .java ke project
7. [ ] Tambahkan mysql-connector-j.jar ke Libraries
8. [ ] Buat GUI Forms di NetBeans GUI Builder
9. [ ] Edit DatabaseConnection.java (sesuaikan username/password)
10. [ ] Clean and Build
11. [ ] Run project
12. [ ] Test login dengan username: admin, password: admin123

---

**Semua file sudah siap! Ikuti panduan step-by-step dan project akan berjalan sempurna! 🚀**
