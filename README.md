# Penyimpanan Senjata BP8

Sistem manajemen penyimpanan senjata berbasis console application yang dibangun menggunakan bahasa pemrograman Java. Project ini merupakan tugas kelompok dengan fokus pada implementasi operasi CRUD (Create, Read, Update, Delete) menggunakan array.

## 📋 Anggota Tim

- **Devan**
- **Ferdia**
- **Fachriel**

## 🎯 Deskripsi Project

Project ini adalah aplikasi console Java yang memungkinkan pengguna untuk mengelola data penyimpanan senjata dengan fitur-fitur dasar:
- Menambahkan data senjata baru
- Menampilkan daftar senjata yang tersimpan
- Memperbarui informasi senjata
- Menghapus data senjata
- Mengelola jumlah senjata untuk setiap jenis

## ✨ Fitur Utama

1. **Tambah Senjata** - Menambahkan senjata baru beserta jumlahnya
2. **Tampilkan Daftar Senjata** - Menampilkan seluruh daftar senjata yang tersimpan dengan jumlahnya
3. **Perbarui Senjata** - Mengubah nama atau jumlah senjata yang sudah ada
4. **Hapus Senjata** - Menghapus data senjata dari sistem
5. **Keluar** - Menutup aplikasi

## 🛠️ Teknologi yang Digunakan

- **Bahasa Pemrograman**: Java
- **IDE**: NetBeans
- **Build Tool**: Apache Ant
- **Manajemen Data**: Array

## 📦 Spesifikasi Teknis

- **Maksimal Senjata**: 10 unit
- **Struktur Data**: Array untuk menyimpan nama senjata dan jumlah
- **Input/Output**: Scanner untuk input pengguna

## 🚀 Cara Menggunakan

### Prasyarat
- Java Development Kit (JDK) 8 atau lebih tinggi
- NetBeans IDE (opsional, bisa compile manual)

### Menjalankan Project

#### Menggunakan NetBeans:
1. Buka NetBeans IDE
2. Pilih `File → Open Project`
3. Navigasi ke folder `PenyimpananSenjataBP8`
4. Klik `Run Project` atau tekan `F6`

#### Menjalankan dari Command Line:
```bash
# Compile
javac src/penyimpanansenjatabp8/ProjectKelompok8.java -d build/classes

# Run
java -cp build/classes penyimpanansenjatabp8.ProjectKelompok8
```

## 📖 Panduan Penggunaan

Setelah program berjalan, Anda akan melihat menu utama:

```
=== Menu Penyimpanan Senjata ===
1. Tambah Senjata
2. Tampilkan Daftar Senjata
3. Perbarui Senjata
4. Hapus Senjata
5. Keluar
Pilih menu:
```

### Contoh Penggunaan:

**Menambah Senjata:**
- Pilih menu `1`
- Masukkan nama senjata (contoh: Pistol)
- Masukkan jumlah (contoh: 5)

**Menampilkan Daftar:**
- Pilih menu `2`
- Akan menampilkan semua senjata yang tersimpan

**Memperbarui Senjata:**
- Pilih menu `3`
- Pilih nomor senjata yang ingin diupdate
- Masukkan nama dan jumlah baru

**Menghapus Senjata:**
- Pilih menu `4`
- Pilih nomor senjata yang ingin dihapus

## 📁 Struktur Folder

```
PenyimpananSenjataBP8/
├── src/
│   └── penyimpanansenjatabp8/
│       └── ProjectKelompok8.java
├── build/
│   └── classes/
│       └── penyimpanansenjatabp8/
├── nbproject/
├── lib/
├── build.xml
├── manifest.mf
└── README.md
```

## 📝 Catatan Pengembangan

- Array memiliki kapasitas maksimal 10 senjata
- Program akan memberitahu jika penyimpanan penuh
- Validasi input dilakukan untuk memastikan data yang benar
- Menggunakan Scanner untuk menerima input dari pengguna

## 🔄 Rencana Pengembangan Masa Depan

- [ ] Implementasi database untuk menyimpan data permanen
- [ ] GUI (Graphical User Interface)
- [ ] Fitur search/filter senjata
- [ ] Export data ke file (CSV/JSON)
- [ ] Implementasi Map/HashMap untuk fleksibilitas lebih

## 📄 Lisensi

Project ini dibuat untuk tujuan akademik.

## 📞 Kontak

Untuk pertanyaan atau saran, silakan hubungi anggota tim di atas.

---

**Last Updated**: 2026-06-10
