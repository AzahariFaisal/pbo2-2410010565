# p11-jdbc-dasar

Praktikum PBO 2 Pertemuan 11: **Akses Database dengan JDBC**

## 1. Identitas Proyek

| Item | Isi |
|---|---|
| Nama | Azahari Faisal |
| NPM | (241001056)|
| Program Studi | Teknik Informatika |
| Universitas | UNISKA Banjarmasin |
| Mata Kuliah | Pemrograman Berbasis Objek 2 (TIF1508) |
| Dosen | Dr. Muhammad Edya Rosadi, S.Kom., M.Kom |
| Proyek | `p11-jdbc-dasar` (package `id.ac.uniska.pbo2.p11`) |

## 2. Tujuan Praktikum

- Menyiapkan database MySQL di Laragon dan menjalankan skrip SQL.
- Menambahkan MySQL Connector/J melalui Maven dan membuka koneksi JDBC.
- Menjalankan INSERT, SELECT, UPDATE, dan DELETE dengan `PreparedStatement`.
- Menutup resource JDBC dengan try-with-resources.
- Menjelaskan bahaya SQL injection dan menyimpan kredensial di luar kode.

## 3. Teknologi

JDK 21, Apache NetBeans, Maven, MySQL 8 (Laragon), HeidiSQL, MySQL Connector/J 8.4.0, JDBC.

## 4. Struktur Proyek

```
p11-jdbc-dasar/
├── pom.xml
├── .gitignore
├── config.example.properties      <- contoh, ikut GitHub
├── config.properties              <- kredensial asli, TIDAK ikut GitHub
├── database/
│   └── pbo2_perpustakaan.sql      <- skrip dari dosen (tidak diubah)
├── screenshots/                   <- tempat tangkapan layar bukti
└── src/main/java/id/ac/uniska/pbo2/p11/
    ├── KoneksiDatabase.java       <- konfigurasi koneksi terpusat
    ├── UjiKoneksi.java            <- Praktikum 4
    ├── CrudBukuKonsol.java        <- Praktikum 5
    ├── DemoSqlInjection.java      <- Praktikum 6
    └── CrudAnggotaKonsol.java     <- Latihan mandiri (tugas utama)
```

## 5. Cara Membuat Database

1. Buka Laragon, klik **Start All** sampai MySQL aktif.
2. Klik **Database** (membuka HeidiSQL), lalu **Open**.
3. Menu **File > Load SQL file**, pilih `database/pbo2_perpustakaan.sql`.
4. Tekan **F9** untuk menjalankan, lalu **F5** untuk memuat ulang daftar database.
5. Pastikan database `pbo2_perpustakaan` berisi tabel `anggota`, `buku`, `peminjaman`, `pengguna`.

Skrip menghapus dan membuat ulang database, jadi aman dijalankan ulang untuk mengembalikan data awal.

## 6. Cara Konfigurasi Koneksi

1. Salin `config.example.properties` menjadi `config.properties` (di folder yang sama dengan `pom.xml`).
2. Sesuaikan isi dengan MySQL Anda (bawaan Laragon: user `root`, kata sandi kosong):

```
db.url=jdbc:mysql://localhost:3306/pbo2_perpustakaan
db.user=root
db.password=
```

`config.properties` tercantum di `.gitignore` sehingga tidak ikut di-commit. Periksa dengan `git status`.

## 7. Cara Menjalankan

1. Buka proyek di NetBeans (**File > Open Project**), lalu **Clean and Build** (Maven mengunduh Connector/J saat pertama kali).
2. Pastikan MySQL Laragon aktif.
3. Uji koneksi: klik kanan `UjiKoneksi.java` > **Run File**.
4. Tugas utama: klik kanan `CrudAnggotaKonsol.java` > **Run File** (atau **Run Project**).

## 8. Fitur CrudAnggotaKonsol

| Menu | Method | Penjelasan |
|---|---|---|
| 1 | `tambah` | Input NPM (10 digit), nama, prodi, email (boleh kosong = NULL). `INSERT` dengan `RETURN_GENERATED_KEYS`; ID dari MySQL dikembalikan dan dicetak. |
| 2 | `tampilkanSemua` | `SELECT npm, nama, prodi ... ORDER BY npm`, dicetak sebagai tabel teks. |
| 3 | `cariNama` | `WHERE nama LIKE ?` dengan parameter `"%" + kata + "%"`. |
| 4 | `ubahEmail` | `UPDATE ... WHERE npm = ?`; mencetak jumlah baris terpengaruh. |
| 5 | `hapusNpm` | `DELETE ... WHERE npm = ?` setelah konfirmasi y/n; mencetak hasil. |
| 6 | `main` skenario modul | Tambah NPM `2410099999`, cari, ubah email, hapus kembali. |
| 7 | uji foreign key | Mencoba menghapus `2410010001` yang punya data peminjaman. |
| 0 | - | Keluar. |

Keamanan dan kerapian:
- Seluruh query di `CrudAnggotaKonsol` dan `CrudBukuKonsol` memakai `PreparedStatement` dengan parameter `?`.
- `Connection`, `PreparedStatement`, dan `ResultSet` dibuka dengan try-with-resources.
- Kesalahan MySQL diterjemahkan: kode 1062 (duplikat/UNIQUE), 1451 (FOREIGN KEY), SQLState `08xxx` (koneksi gagal).
- Satu method untuk setiap operasi; `main` hanya menampilkan menu dan memanggil method.
- Catatan: `DemoSqlInjection.loginTidakAman()` sengaja memakai `Statement` dan penggabungan String, **hanya sebagai demonstrasi** sesuai modul.

## 9. Bukti Screenshot

> Isi sendiri setelah menjalankan program. Simpan gambar di folder `screenshots/`.

| No | Pengujian | Screenshot |
|---|---|---|
| 1 | Hasil `UjiKoneksi` | `![](screenshots/01-uji-koneksi.png)` |
| 2 | Menu utama | `![](screenshots/02-menu.png)` |
| 3 | Tambah anggota (ID tampil) | `![](screenshots/03-tambah.png)` |
| 4 | Tampilkan semua | `![](screenshots/04-tampilkan.png)` |
| 5 | Cari nama | `![](screenshots/05-cari.png)` |
| 6 | Ubah email (baris terpengaruh) | `![](screenshots/06-ubah-email.png)` |
| 7 | Hapus dengan konfirmasi | `![](screenshots/07-hapus.png)` |
| 8 | NPM duplikat ditolak | `![](screenshots/08-duplikat.png)` |
| 9 | Hapus `2410010001` ditolak (FK) | `![](screenshots/09-foreign-key.png)` |
| 10 | Skenario modul (menu 6) | `![](screenshots/10-skenario-modul.png)` |
| 11 | Hasil `DemoSqlInjection` | `![](screenshots/11-sql-injection.png)` |

## 10. Pengujian Wajib

| No | Pengujian | Cara | Hasil |
|---|---|---|---|
| 1 | Tambah anggota | Menu 1 | _(isi setelah dijalankan)_ |
| 2 | Tampilkan semua | Menu 2 | _(isi)_ |
| 3 | Cari nama | Menu 3, kata `si` | _(isi)_ |
| 4 | Ubah email | Menu 4 | _(isi)_ |
| 5 | Hapus | Menu 5 | _(isi)_ |
| 6 | NPM duplikat ditolak | Menu 1 dengan NPM `2410010001` | _(isi; seharusnya ditolak UNIQUE)_ |
| 7 | Hapus anggota berpeminjaman | Menu 7 | _(isi; seharusnya ditolak FOREIGN KEY)_ |
| 8 | SQL injection | Jalankan `DemoSqlInjection` | _(isi)_ |

## 11. Jawaban Eksperimen Praktikum 6

> Bagian "Hasil pengamatan saya" **harus diisi sendiri** setelah menjalankan eksperimen. Penjelasan di bawahnya diturunkan dari kode dan modul. Kembalikan kondisi seperti semula setelah tiap eksperimen.

### Eksperimen 1: Laragon di-Stop, lalu jalankan `UjiKoneksi`
- **Prosedur:** Laragon > Stop, jalankan `UjiKoneksi`.
- **Penjelasan:** `DriverManager.getConnection` tidak dapat menjangkau server di port 3306 sehingga melempar `SQLException`. `UjiKoneksi` menangkapnya dan mencetak `Koneksi gagal: ...`. Modul menyebut gejala umum untuk kasus ini: *Communications link failure*.
- **Hasil pengamatan saya:** _(cd C:\Users\User\Documents\pbo2-2410010565\p11-jdbc-dasar; "JAVA_HOME=C:\\Program Files\\Eclipse Adoptium\\jdk-25.0.4.101-hotspot" cmd /c "\"C:\\Users\\User\\Downloads\\netbeans-31-bin\\netbeans\\java\\maven\\bin\\mvn.cmd\" -Dexec.vmArgs= \"-Dexec.args=${exec.vmArgs} -classpath %classpath ${exec.mainClass} ${exec.appArgs}\" \"-Dexec.executable=C:\\Program Files\\Eclipse Adoptium\\jdk-25.0.4.101-hotspot\\bin\\java.exe\" -Dexec.mainClass=id.ac.uniska.pbo2.p11.UjiKoneksi -Dexec.classpathScope=runtime -Dexec.appArgs= -Dmaven.ext.class.path=C:\\Users\\User\\Downloads\\netbeans-31-bin\\netbeans\\java\\maven-nblib\\netbeans-eventspy.jar --no-transfer-progress process-classes org.codehaus.mojo:exec-maven-plugin:3.6.3:exec"
Scanning for projects...

------------------< id.ac.uniska.pbo2:p11-jdbc-dasar >------------------
Building p11-jdbc-dasar 1.0-SNAPSHOT
  from pom.xml
--------------------------------[ jar ]---------------------------------

--- resources:3.4.0:resources (default-resources) @ p11-jdbc-dasar ---
skip non existing resourceDirectory C:\Users\User\Documents\pbo2-2410010565\p11-jdbc-dasar\src\main\resources

--- compiler:3.15.0:compile (default-compile) @ p11-jdbc-dasar ---
Nothing to compile - all classes are up to date.

--- exec:3.6.3:exec (default-cli) @ p11-jdbc-dasar ---
Koneksi gagal: Communications link failure

The last packet sent successfully to the server was 0 milliseconds ago. The driver has not received any packets from the server.
------------------------------------------------------------------------
BUILD SUCCESS
------------------------------------------------------------------------
Total time:  4.372 s
Finished at: 2026-12-06T16:21:00+08:00
------------------------------------------------------------------------
)_

### Eksperimen 2: `config.properties` diganti nama menjadi `config.txt`
- **Prosedur:** Ganti nama file, jalankan `UjiKoneksi`, lalu kembalikan namanya.
- **Penjelasan:** `bacaKonfigurasi()` di `KoneksiDatabase` memeriksa `Files.exists(...)` dan melempar `IllegalStateException("File config.properties tidak ditemukan. ...")`. Method `buka()` memanggilnya, dan `UjiKoneksi.main` hanya menangkap `SQLException`, jadi exception ini tidak tertangkap dan muncul sebagai stack trace.
- **Hasil pengamatan saya:** _(tidak bisa di running)_

### Eksperimen 3: kode buku `PBO-101` diubah menjadi `PBO-001` di `CrudBukuKonsol`
- **Prosedur:** Ubah argumen kode pada pemanggilan `tambah(...)`, jalankan, lalu kembalikan.
- **Penjelasan:** `PBO-001` sudah ada di tabel `buku`, sedangkan kolom `kode` berconstraint **UNIQUE**. MySQL menolak INSERT dengan error *Duplicate entry* (kode 1062) dan `SQLException` dilempar dari `tambah`.
- **Hasil pengamatan saya:** _(QLIntegrityConstraintViolationException: Duplicate entry 'PBO-001' for key ... (pesan lengkapnya dari output Anda).
Kembalikan menjadi "PBO-101")_

### Eksperimen 4: baris `ps.setString(1, "%" + kata + "%")` dihapus dari `cariJudul`
- **Prosedur:** Hapus baris tersebut, jalankan, lalu kembalikan.
- **Penjelasan:** Query punya satu parameter `?` yang tidak pernah diberi nilai. Saat `executeQuery()` dipanggil, driver melempar `SQLException` karena parameter 1 belum diisi, sehingga pencarian tidak jalan. Pada `CrudBukuKonsol`, `main` meneruskan exception (`throws SQLException`) sehingga program berhenti dengan stack trace.
- **Hasil pengamatan saya:** _((Username yang diketik: admin' -- 
SQL yang dikirim: SELECT COUNT(*) FROM pengguna WHERE username = 'admin' -- ' AND password_hash = SHA2('tebakan', 256)
Login dengan penggabungan String: BERHASIL
Login dengan PreparedStatement : ditolak))_

### Uji SQL injection (`admin' -- `)

| | Penggabungan String | PreparedStatement |
|---|---|---|
| Query | `... WHERE username = 'admin' -- ' AND password_hash = SHA2('tebakan', 256)` | `... WHERE username = ? AND password_hash = SHA2(?, 256)` |
| Efek input | `'` menutup string, `-- ` (dua strip + spasi) menjadi komentar MySQL, pemeriksaan kata sandi ikut terkomentari | Seluruh `admin' -- ` dikirim sebagai **data**; tidak ada username dengan nilai itu |
| Hasil yang diharapkan | login BERHASIL tanpa kata sandi benar | login ditolak |

- **Hasil pengamatan saya:** _(tempel keluaran `DemoSqlInjection`)_

### Jawaban pertanyaan modul: mengapa MySQL menolak penghapusan `2410010001`
Anggota ini (id 1) tercatat di tabel `peminjaman` pada kolom `anggota_id`, yang memiliki `FOREIGN KEY fk_peminjaman_anggota` ke `anggota(id)`. Menghapus baris induk akan membuat data peminjaman menunjuk anggota yang tidak ada (yatim), sehingga MySQL menolak (error 1451).

## 12. Deklarasi Penggunaan AI

saya emnggunakan ai untuk memahami dan membantu mengarahkan untuk membuat proyek ini dan membantu mengamati dari setiap eksperiman

## 13. Git

```
git status          # pastikan config.properties TIDAK muncul
git add .
git commit -m "P11: koneksi JDBC dan CRUD anggota dengan PreparedStatement"
git push
```
