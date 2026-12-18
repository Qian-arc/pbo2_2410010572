# Pertemuan 12 — Integrasi GUI dan Database dengan DAO (`p12-dao-jdbc-siperpus`)

- **Nama:** Rizqian Ardy Rahman
- **NPM:** 2410010572
- **Kelas:** 5C
- **Mata Kuliah:** Pemrograman Berorientasi Objek 2 (PBO 2)

---

## Jawaban Eksperimen Praktikum 6

### 1. Uji Persistensi Data (Tutup & Buka Ulang Aplikasi)
- **Pengamatan:** Setelah menambahkan, mengubah, atau menghapus data buku melalui GUI, lalu aplikasi ditutup dan dijalankan kembali (`AplikasiBuku.java`), seluruh perubahan data tetap tersimpan dan tampil sesuai kondisi terakhir.
- **Kesimpulan:** Berbeda dengan `BukuDaoMemori` (Pertemuan 10) yang menyimpan data sementara di RAM sehingga hilang saat aplikasi ditutup, `BukuDaoJdbc` menyimpan data secara permanen ke tabel `buku` pada database MySQL (`pbo2_perpustakaan`).

### 2. Uji Kode Buku Duplikat (`UNIQUE` Constraint)
- **Pengamatan:** Ketika mencoba menambahkan atau mengubah buku menggunakan kode yang sudah ada di database (misalnya `PBO-001`), penyimpanan ditolak dan aplikasi menampilkan dialog pesan kesalahan: *"Kode buku 'PBO-001' sudah terdaftar."* tanpa membuat aplikasi *crash*.
- **Kesimpulan:** Kolom `kode` di MySQL memiliki batasan `UNIQUE` yang memicu `SQLException` dengan kode error `1062`. `BukuDaoJdbc` menangkap error tersebut dan membungkusnya ke dalam `DataAksesException` agar `BukuController` dapat menampilkan pesan yang mudah dipahami pengguna.

### 3. Uji Koneksi Database Terputus (MySQL Dimatikan)
- **Pengamatan:** Saat layanan MySQL di Laragon dihentikan lalu aplikasi dijalankan atau dilakukan operasi CRUD/pencarian, aplikasi tidak berhenti paksa (*force close*), melainkan menampilkan dialog kesalahan (*JOptionPane*) yang menginformasikan kegagalan akses database.
- **Kesimpulan:** Penanganan *exception* (`try-catch` pada `BukuDaoJdbc` dan `BukuController`) menjaga agar error teknis JDBC (`SQLException`) tidak langsung menjatuhkan antarmuka Swing.

### 4. Uji Pergantian Implementasi DAO (`BukuDaoJdbc` ke `BukuDaoMemori`)
- **Pengamatan:** Dengan hanya mengubah satu baris pada `AplikasiBuku.java` (dari `new BukuDaoJdbc()` menjadi `new BukuDaoMemori()`), aplikasi tetap berjalan normal menggunakan penyimpanan memori tanpa perlu mengubah satu baris pun kode di `BukuController`, `PanelBuku`, `DialogBuku`, maupun `JendelaBuku`.
- **Kesimpulan:** Penerapan pola **DAO (Data Access Object)** melalui antarmuka `BukuDao` berhasil memisahkan logika tampilan/kontroler dari mekanisme penyimpanan data (*loose coupling*), sehingga sumber data sangat mudah diganti atau diuji.

### 5. Uji Pencarian Data (`LIKE`)
- **Pengamatan:** Memasukkan potongan kata kunci (seperti sebagian kode, judul, atau nama penulis) pada kolom pencarian lalu menekan tombol **Cari** atau **Enter** langsung menyaring baris tabel sesuai hasil query `SELECT ... WHERE kode LIKE ? OR judul LIKE ? OR penulis LIKE ?`. Saat kolom pencarian dikosongkan lalu dicari lagi, seluruh data buku ditampilkan kembali.
- **Kesimpulan:** Penggunaan `PreparedStatement` dengan parameter `?` membuat proses pencarian aman dari *SQL Injection* sekaligus fleksibel untuk pencarian parsial.

---

## Deklarasi Penggunaan AI

- **Alat yang digunakan:** Gemini
- **Keperluan:**
  - Membantu menyusun dan memperbaiki kode kelas Swing (`DialogBuku`, `PanelBuku`, `JendelaBuku`), kelas DAO-JDBC (`Database`, `DataAksesException`, `BukuDaoJdbc`), `BukuController`, dan `AplikasiBuku`.
  - Membantu *troubleshooting* error kompilasi di Apache NetBeans (seperti penghapusan method `main` bawaan form dan pengaturan `Border Layout`).
  - Membantu panduan pembuatan database `pbo2_perpustakaan` menggunakan Laragon dan HeidiSQL serta penyusunan dokumentasi `README.md`.
