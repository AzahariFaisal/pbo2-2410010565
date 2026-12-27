# P06 — Validasi Input dan Kegunaan

- Nama: Azahari Faisal
- NPM: 2410010565
- Kelas: 5B Reguler Banjarmasin
- Mata Kuliah: Pemrograman Berorientasi Objek 2

## Aturan Validasi (`Validator.java`)

| Isian | Aturan |
|---|---|
| Nama | wajib diisi, tidak boleh berisi angka |
| NPM | tepat 10 digit angka |
| Email | format nama@contoh.com |
| Nomor HP | 10–13 digit angka |
| Program Studi | wajib dipilih |

`UjiValidator.java` berisi 15 kasus uji, termasuk nama berisi angka.

## Peer Review (Rahmat Ramadhan)

di dalam folder dokumentasi

| No | Temuan | Skor | Perbaikan | Commit |
|---|---|---|---|---|
| 1 | Validasi tidak terlalu detail | 1 | Pesan di bawah tiap isian, garis merah, jumlah kesalahan, fokus ke kesalahan pertama | `P06: perbaiki validasi, umpan balik, dan aksesibilitas form` |
| 2 | Desain form belum rapi | 1 | Disusun ulang dengan GridBagLayout | `P06: perbaiki validasi, umpan balik, dan aksesibilitas form` |
| 7 | Nomor HP masih menerima huruf | 1 | `keyTyped` menolak selain angka | `P06: perbaiki validasi, umpan balik, dan aksesibilitas form` |
| 8 | Desain polos | 1 | Tombol Daftar hijau, tombol Batal merah | `P06: perbaiki validasi, umpan balik, dan aksesibilitas form` |

## Aksesibilitas

Label terhubung ke isian (`labelFor`, `displayedMnemonic`), tombol memiliki mnemonic (Alt+D, Alt+B), isian NPM memiliki tooltip, dan Batal meminta konfirmasi jika form berisi data.

## Eksperimen Praktikum 4

| No | Percobaan (dari modul) | Hasil pengamatan |
|---|---|---|
| 1 | [	Ketik huruf pada isian NPM] | [Huruf tidak masuk ke isian. Di txtNpmKeyTyped, syarat !Character.isDigit(karakter) bernilai benar sehingga evt.consume() membatalkan karakter itu.] |
| 2 | [	Isi email siti@, lalu tekan Tab] | [Pesan "Format email: nama@contoh.com" dan garis merah muncul saat fokus meninggalkan isian email (event focusLost), bukan saat mengetik.] |
| 3 | [Klik isian Nama tanpa mengetik, lalu tekan Tab] | [Tidak ada pesan, karena txtNamaFocusLost hanya memeriksa jika isian tidak kosong. Isian kosong baru diperiksa saat Daftar diklik.] |
| 4 | [Centang persetujuan, lalu klik Daftar dengan form kosong] | [Muncul lima pesan kesalahan dan ringkasan jumlahnya. Fokus pindah ke isian Nama, yaitu kesalahan pertama.] |
| 5 | [	Tekan Alt + N] | [Fokus pindah ke isian Nama. Diatur oleh displayedMnemonic (N) dan labelFor (txtNama) pada lblNama.] |
| 6 | [Isi beberapa isian, klik Batal, pilih No] | [Data tetap ada, karena method berhenti (return) jika jawaban bukan Yes.] |

## Tangkapan Layar

![Validasi](dokumentasi/validasi-email.png)
![Navigator](dokumentasi/navigator-komponen.png)

ada di dalam folder dokumentasi

## Deklarasi Penggunaan AI

AI digunakan untuk penjelasan kesalahan dan penyusunan dokumentasi.dan memandu saya memperbaiki kembali sesuai dengan komen dari bapak.
