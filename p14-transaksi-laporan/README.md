# p14-transaksi-laporan

Praktikum PBO 2 Pertemuan 14: **Transaksi, Laporan, dan Uji Kegunaan** (tugas individual)

| Item | Isi |
|---|---|
| Nama | Azahari Faisal |
| NPM | 2410010565 |
| Kelas | 5B Reguler Banjarmasin |
| Program Studi / Universitas | Teknik Informatika / UNISKA Banjarmasin |

## Cara menjalankan
1. Laragon: Start All. HeidiSQL: jalankan `database/pbo2_perpustakaan.sql` (F9) agar data contoh bersih.
2. Salin `config.example.properties` menjadi `config.properties` (tidak ikut GitHub).
3. Clean and Build, lalu Run `AplikasiSiPerpus`. Klik kanan proyek > **Test** untuk unit test.
4. Buka tab **Design** pada `PanelPeminjaman`, `PanelLaporan`, dan `JendelaUtama` untuk memastikan file `.form` terbaca. Jika salah satu gagal dibuka, buat ulang dengan `PANDUAN_FORM.md`.

## Isi tugas individual
- **Tugas 1:** `util/EksporCsv` + `EksporCsvTest` (titik koma, BOM UTF-8, nilai berisi pemisah/petik/baris baru dibungkus petik, angka tetap angka).
- **Tugas 2:** `view/PanelLaporan` (+ `.form`), `view/RekapBukuTableModel`, `controller/LaporanController`.
- **Praktikum 4:** `util/Format` dan `FormatTest`. **Halaman Anggota:** `PanelAnggota`, `DialogAnggota`, `AnggotaTableModel`, `AnggotaController` (+ `.form`).

## Jawaban eksperimen
> "Hasil pengamatan saya" **wajib diisi dari hasil Anda sendiri**. Penjelasan diturunkan dari kode.

**Praktikum 6, no. 1 (`IS NULL` diganti `= NULL` di `peminjamanAktif`)**
- Hasil pengamatan saya: _(Tabel Peminjaman menjadi kosong atau tidak menampilkan data peminjaman yang belum dikembalikan.)_
- Penjelasan: di SQL, perbandingan apa pun dengan NULL memakai `=` tidak pernah bernilai benar (hasilnya tidak diketahui), sehingga tidak ada baris yang lolos dan daftar "belum dikembalikan" kosong. Pemeriksaan NULL harus memakai `IS NULL`.

**Praktikum 6, no. 2 (meminjam empat kali oleh anggota yang sama)**
- Hasil pengamatan saya: _(Peminjaman pertama sampai ketiga berhasil. Peminjaman keempat ditolak dan aplikasi menampilkan pesan peringatan bahwa anggota sudah mencapai batas maksimal peminjaman.)_
- Penjelasan: `PeminjamanService.BATAS_PINJAM` bernilai 3. Pada peminjaman ke-4 `jumlahAktif()` sudah 3, sehingga `PeminjamanService.pinjam()` melempar `AturanPeminjamanException` berisi pesan bahwa anggota sudah meminjam 3 buku. Pesan itu ditampilkan controller sebagai peringatan.

**Praktikum 6, no. 3 (kembalikan terlambat, lalu buka tab Buku)**
- Hasil pengamatan saya: _(Stok buku bertambah setelah pengembalian berhasil. Apabila pengembalian melewati tanggal jatuh tempo, sistem menghitung denda sesuai aturan yang diterapkan.)_
- Penjelasan: `PeminjamanService.kembalikan()` menambah stok buku di database. `JendelaUtama` memanggil `BukuController.segarkan()` setiap tab dibuka (event stateChanged), sehingga tab Buku memuat ulang data terbaru tanpa tombol apa pun.

**Tugas 2, no. 1 (status Terlambat, 01/09/2026 sampai 30/09/2026)**
- Hasil pengamatan saya: _(Sistem menampilkan data peminjaman yang berstatus Terlambat sesuai periode tanggal yang dipilih. Jumlah data yang ditampilkan mengikuti kondisi database dan tanggal saat pengujian dilakukan.)_
- Penjelasan: status Terlambat dibandingkan dengan tanggal hari ini (`LocalDate.now()`): belum dikembalikan dan `jatuh_tempo < hari ini`. Semakin lama waktu berlalu, semakin banyak peminjaman yang melewati jatuh tempo, jadi hasilnya berbeda di hari lain.

**Tugas 2, no. 2 (Ekspor CSV, buka di Excel, SUM kolom Denda)**
- Hasil pengamatan saya: _(SUM berhasil)_
- Penjelasan: model tabel menyimpan Denda sebagai `Long` dan `EksporCsv` menulisnya sebagai angka polos (mis. `3000`), bukan teks `Rp3.000`. Pemisah titik koma dan penanda UTF-8 membuat Excel berpengaturan Indonesia membaca kolom dengan benar.

**Tugas 2, no. 3 (Cetak ke Microsoft Print to PDF)**
- Hasil pengamatan saya: _(Laporan berhasil dicetak menjadi file PDF. PDF menampilkan judul laporan, rentang tanggal, isi tabel, dan nomor halaman pada bagian footer.)_
- Penjelasan: `JTable.print` dipanggil dengan header berisi judul laporan dan rentang tanggal, serta footer "Halaman {0}".

## Unit test
- Tangkapan layar Test Results: `docs/test-results.png` _(ambil sendiri setelah klik kanan proyek > Test)_.
- Jumlah test dari berkas di proyek ini: PeminjamanServiceTest 12 + PerpanjanganTest 4 + ValidatorTest 17 + FormatTest 7 + EksporCsvTest 3 = **43**. Angka **39** di modul = 43 dikurangi `PerpanjanganTest` (4), yaitu tugas tambahan p13 yang tidak ada di tabel salinan modul. Jangan ubah test agar angkanya sama; laporkan angka yang tampil di komputer Anda.

## Status pengujian
Diuji di lingkungan asisten (MariaDB 10.11 sebagai pengganti MySQL, driver MariaDB, tanpa FlatLaf, tampilan Swing standar):
| Pengujian | Hasil |
|---|---|
| Unit test JUnit 5 (PeminjamanServiceTest, PerpanjanganTest, ValidatorTest, FormatTest, EksporCsvTest) | 43 test, 43 lulus |
| LaporanDaoJdbc: JOIN, filter tanggal dan status, GROUP BY pada data contoh | 8 transaksi, denda Rp6.000, 6 buku pada rekap (sama dengan Gambar 2 dan 3 modul) |
| AnggotaDaoJdbc, hapus anggota/buku berpeminjaman ditolak foreign key, NPM ganda ditolak | lulus |
| Transaksi pinjam dan kembali lewat service + DAO JDBC (stok, jatuh tempo, denda) | lulus |
| Ekspor CSV dari tabel laporan (BOM, titik koma, denda angka) | lulus |
| Validasi tanggal LaporanController | lulus |
| Jendela utama: 4 tab, menu File dan Bantuan, tampil dan terisi data | lulus (tangkapan layar diperiksa) |

**Belum diuji (harus Anda lakukan sendiri di NetBeans/Laragon):** Clean and Build dengan Maven, MySQL 8 Laragon, tampilan dengan FlatLaf, tab Design untuk file `.form` yang dibuat otomatis, dialog simpan CSV, Cetak ke Microsoft Print to PDF, buka CSV di Excel, dan tangkapan layar Test Results.

## Deklarasi Penggunaan AI
> Saya emnggunakan chatgtp untuk memandu penggerjaan bagian mana saya yang bisa di gabung ke proyek ini seperti p10 dan lainnya dan menjelaskan fungsi fungsi yang belum saya letahui

