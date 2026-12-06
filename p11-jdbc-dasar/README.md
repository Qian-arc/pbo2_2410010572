# Praktikum 11: Akses Database dengan JDBC

## 1. Keluaran `CrudAnggotaKonsol`

![Output CrudAnggotaKonsol](output-crud-anggota.png)

**Catatan penghapusan anggota NPM `2410010572`:**
Jika mencoba menghapus anggota dengan NPM `2410010001`, MySQL menolaknya dengan error `SQLIntegrityConstraintViolationException: Cannot delete or update a parent row: a foreign key constraint fails`. Hal ini terjadi karena data anggota tersebut (`id = 1`) masih direferensikan oleh kolom `anggota_id` pada tabel `peminjaman` melalui constraint `FOREIGN KEY (fk_peminjaman_anggota)`.

## 2. Jawaban Eksperimen Praktikum 6

1. **Laragon dihentikan (`Stop`), lalu `UjiKoneksi` dijalankan:**
   Muncul pesan `Koneksi gagal: Communications link failure. The last packet sent successfully to the server was 0 milliseconds ago. The driver has not received any packets from the server.` karena layanan server MySQL di port `3306` sedang tidak aktif.

2. **File `config.properties` diubah menjadi `config.txt`, lalu `UjiKoneksi` dijalankan:**
   Terjadi exception `java.lang.IllegalStateException: File config.properties tidak ditemukan. Salin config.example.properties menjadi config.properties.` yang dilempar dari method `bacaKonfigurasi()` di kelas `KoneksiDatabase`.

3. **Kode buku `PBO-101` diubah menjadi `PBO-001` di `CrudBukuKonsol`:**
   Perintah `INSERT` ditolak dengan error `SQLIntegrityConstraintViolationException: Duplicate entry 'PBO-001' for key 'buku.kode'`. Constraint yang bekerja adalah **`UNIQUE`** pada kolom `kode` di tabel `buku` karena kode `PBO-001` sudah ada di database.

4. **Baris `ps.setString(1, "%" + kata + "%")` dihapus di method `cariJudul`:**
   Terjadi `java.sql.SQLException: No value specified for parameter 1` karena placeholder tanda tanya (`?`) pada query `PreparedStatement` tidak diberi nilai sebelum `executeQuery()` dijalankan.

## 3. Deklarasi Penggunaan AI

* **Alat yang dipakai:** Gemini
* **Keperluan:** Membantu memahami langkah praktikum JDBC di NetBeans dan HeidiSQL, memeriksa struktur file konfigurasi (`.gitignore` dan `config.properties`), serta menyusun dan memverifikasi kode `CrudAnggotaKonsol` dan rangkuman jawaban eksperimen.
