# p12-dao-jdbc-siperpus

Praktikum PBO 2 Pertemuan 12: **Integrasi GUI dan Database dengan DAO**

## 1. Identitas

| Item | Isi |
|---|---|
| Nama | Azahari Faisal |
| NPM | 2410010565 |
| Kelas | 5B Reguler Banjarmasin |
| Program Studi | Teknik Informatika |
| Universitas | UNISKA Banjarmasin |
| Mata Kuliah | Pemrograman Berbasis Objek 2 (TIF1508) |

## 2. Tujuan Praktikum
- Menulis implementasi DAO dengan JDBC untuk interface yang sudah ada.
- Mengganti penyimpanan memori dengan MySQL tanpa mengubah view dan controller.
- Mengubah baris ResultSet menjadi object model.
- Menangani kegagalan database dan menampilkan pesan yang dapat dipahami pengguna.

## 3. Teknologi
JDK 21 atau lebih baru (pom memakai release 25 sesuai Pertemuan 10), Apache NetBeans (GUI Builder untuk seluruh tampilan Swing, file `.form` tersedia), Maven, MySQL 8 (Laragon), MySQL Connector/J 8.4.0, FlatLaf.

## 4. Konfigurasi Database
1. Laragon: **Start All**. HeidiSQL: **Load SQL file** `database/pbo2_perpustakaan.sql`, **F9**, **F5**.
2. Salin `config.example.properties` menjadi `config.properties` (sejajar `pom.xml`). `config.properties` ada di `.gitignore`.

## 5. Cara Menjalankan
1. Buka proyek di NetBeans, **Clean and Build** (harus `BUILD SUCCESS`).
2. Pastikan MySQL aktif, lalu **Run** `AplikasiBuku`.
3. Tampilan dapat diedit lewat tab **Design** pada `JendelaBuku`, `PanelBuku`, dan `DialogBuku` (file `.form` berasal dari Pertemuan 10 dan tidak diubah).

## 6. Struktur Proyek (MVC + DAO)
```
src/main/java/id/ac/uniska/pbo2/siperpus/
├── AplikasiBuku.java          <- diubah: new BukuDaoJdbc()
├── config/Database.java       <- BARU
├── controller/BukuController  <- diubah: aksi dibungkus jalankan()
├── dao/BukuDao                <- interface (tetap)
├── dao/memori/BukuDaoMemori   <- tetap (dipakai Eksperimen 5)
├── dao/DataAksesException     <- BARU
├── dao/jdbc/BukuDaoJdbc       <- BARU
├── model/Buku
└── view/ JendelaBuku, PanelBuku, DialogBuku, BukuTableModel (+ .form)
```
- **View** (`PanelBuku`, `DialogBuku`): tampilan, tanpa SQL.
- **Controller** (`BukuController`): menghubungkan view dan DAO, menangkap `DataAksesException`.
- **DAO** (`BukuDao` + `BukuDaoJdbc`): seluruh SQL tabel buku, memakai `PreparedStatement` dan try-with-resources.

## 7. Fitur
Tampil data di JTable, cari (kode/judul/penulis), tambah, ubah, hapus, pesan berhasil/gagal, penolakan kode ganda, penolakan hapus buku berpeminjaman, aplikasi tetap hidup saat MySQL mati.

## 8. Eksperimen Praktikum 6
> "Hasil pengamatan saya" **wajib diisi sendiri** dari aplikasi Anda. Penjelasan diturunkan dari kode modul.

### Eksperimen 1: tambah buku, tutup aplikasi, jalankan lagi
- **Hasil pengamatan saya:** _(buku yang ditambahkan dan aplikasi ditutup dan running ulang masih tersimpan dan ada di dalam daftar aplikasi saaat dijalankan)_
- **Penjelasan:** Data disimpan di tabel `buku` MySQL, bukan di memori program, jadi tetap ada setelah aplikasi ditutup. Pada Pertemuan 10, `BukuDaoMemori` menyimpan data di `List`, sehingga data hilang dan kembali ke data contoh saat aplikasi dijalankan lagi.

### Eksperimen 2: hapus buku PBO-001
- **Hasil pengamatan saya:** _(Buku Tidak Dapat Dihapus Cannot delete or update a parent row: a foreign key constraint fails
(`pbo2_perpustakaan`.`peminjaman`, CONSTRAINT `fk_peminjaman_buku`
FOREIGN KEY (`buku_id`) REFERENCES `buku` (`id`)))_
- **Penjelasan:** PBO-001 (id 1) dipakai tabel `peminjaman` melalui `FOREIGN KEY fk_peminjaman_buku`, sehingga MySQL menolak `DELETE` dengan `SQLIntegrityConstraintViolationException`. `BukuDaoJdbc.hapus()` menangkapnya dan melempar `DataAksesException` dengan pesan "Buku tidak dapat dihapus karena sudah memiliki riwayat peminjaman." `BukuController.jalankan()` menangkap exception itu dan meminta view menampilkannya, ditambah "Detail:" yang berasal dari pesan asli MySQL (`getCause()`).

### Eksperimen 3: MySQL dimatikan, klik Cari
- **Hasil pengamatan saya:** _(Data buku gagal dibaca.

Detail: Communications link failure

The last packet sent successfully to the server was 0 milliseconds ago.
The driver has not received any packets from the server.)_
- **Penjelasan:** `query()` gagal membuka koneksi dan melempar `SQLException`, dibungkus `DataAksesException("Data buku gagal dibaca.")`. Controller menampilkannya sebagai dialog beserta detail penyebab (modul menyebut gejala *Communications link failure*). Aplikasi tidak berhenti karena exception ditangkap di `jalankan()`.

### Eksperimen 4: UPDATE di HeidiSQL, lalu klik Cari
- **Perintah:** `UPDATE buku SET judul = 'Pro Git Edisi 2' WHERE kode = 'GIT-001'`
- **Hasil pengamatan saya:** _(judul berubah dan sudah saya kembalikan ke awal lagi)_
- **Penjelasan:** Aplikasi tidak menyimpan salinan data. Setiap klik Cari menjalankan `SELECT` baru lewat `dao.semua()`/`dao.cari()`, sehingga hasilnya selalu membaca kondisi terbaru tabel di MySQL, termasuk perubahan dari HeidiSQL.

### Eksperimen 5: `new BukuDaoJdbc()` diganti `BukuDaoMemori.denganContoh()`
- **Hasil pengamatan saya:** _(aplikasi tetap berjalan namun tidak dapat mengambil keputusan saat ada TAMABAH UBAH HAPUS)_
- **Penjelasan:** `BukuDaoMemori` tidak memakai `Database` sama sekali, jadi aplikasi tetap berjalan walau MySQL mati. Data hanya ada di memori dan hilang saat aplikasi ditutup. Controller dan view tidak berubah karena keduanya hanya mengenal interface `BukuDao`. Untuk percobaan: impor `id.ac.uniska.pbo2.siperpus.dao.memori.BukuDaoMemori` di `AplikasiBuku`. Kembalikan ke `new BukuDaoJdbc()` setelah percobaan.

## 9. Pengujian
| Pengujian | Status |
|---|---|
| Clean and Build | SUDAH DI UJI DAN BUILD SUCCES |
| Data tampil dari MySQL | sudah di uji|
| Tambah, ubah, hapus, cari | sudha di uji dan berhasil |
| Kode ganda ditolak | sudah diterapkan dan berhasil|
| Hapus PBO-001 ditolak | sudah berhasil karena buku dalam peminjamanan|
| MySQL mati: aplikasi tidak berhenti | sudah di uji dan sesuai |
| Tab Design terbuka untuk semua `.form` | sudah di terapkan |

## 10. Deklarasi Penggunaan AI
Saya emnggunakan chatgpt go untuk memahami alur tugas pertemuan 12 dan membantu mengambil langkah yang cepat 
Pengujian dan pengisian hasil eksperimen saya lakukan sendiri.
