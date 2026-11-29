## Jawaban Praktikum 6 — Eksperimen
1. Mengganti BukuDaoMemori.denganContoh() menjadi new BukuDaoMemori()
Jika menggunakan new BukuDaoMemori(), aplikasi akan menampilkan tabel kosong karena data contoh tidak dimuat. Kelas yang perlu diperhatikan adalah AplikasiBuku sebagai tempat pembuatan DAO dan BukuDaoMemori sebagai penyimpanan data di memori.

2. Menambahkan buku berkode PBO-001
Jika kode PBO-001 tidak sesuai format kode yang ditentukan pada validasi aplikasi, dialog akan menampilkan pesan kesalahan. Dialog muncul kembali dengan data yang sebelumnya diisi sehingga pengguna dapat memperbaiki kode tanpa mengisi ulang seluruh data.

3. Memindahkan pemanggilan dao.hapus ke dalam PanelBuku
PanelBuku harus mengimpor kelas BukuDao atau implementasi DAO yang digunakan. Hal ini melanggar pola MVC karena View menjadi bergantung langsung pada akses data. Seharusnya proses penghapusan ditangani oleh Controller, sedangkan View hanya bertugas menampilkan antarmuka dan menerima interaksi pengguna.

4. Menambahkan method List<Buku> stokHabis() pada interface BukuDao
Kelas BukuDaoMemori akan gagal dikompilasi jika belum mengimplementasikan method stokHabis(). Hal ini terjadi karena kelas tersebut mengimplementasikan interface BukuDao, sehingga wajib menyediakan implementasi seluruh method yang dideklarasikan dalam interface.

5. Menambahkan tombol Cetak pada PanelBuku tanpa membuat event
Kelas yang perlu diubah adalah BukuController, karena Controller bertugas mengatur tindakan ketika pengguna berinteraksi dengan tombol. PanelBuku tidak seharusnya menangani proses pencetakan karena tugasnya hanya mengelola tampilan antarmuka.

## Deklarasi Penggunaan AI

Dalam pengerjaan tugas Praktikum P10 ini, saya menggunakan ChatGPT sebagai alat bantu untuk:

1. Membantu memahami konsep Model-View-Controller (MVC) dan Data Access Object (DAO).
2. Membantu memahami struktur proyek Maven dan pembagian package.
3. Membantu proses penulisan serta pemeriksaan kode program Java.
4. Membantu mengidentifikasi dan memperbaiki kesalahan program.

Seluruh kode dan hasil pengerjaan tetap diperiksa dan diuji kembali menggunakan Apache NetBeans IDE.

