# P04 — Layout Manager dan Desain Form

- Nama: Azahari Faisal
- NPM: 2410010565
- Kelas: 5B Reguler Banjarmasin
- Mata Kuliah: Pemrograman Berorientasi Objek 2

## Daftar Form

1. `GaleriLayout`: BorderLayout, FlowLayout, GridLayout, BoxLayout, dan gabungan.
2. `FormBiodata`: form biodata mahasiswa dengan layout bersarang.
3. `FormAnggotaPerpustakaan`: form pendaftaran anggota perpustakaan.

## Sketsa Form Anggota Perpustakaan

![Sketsa form](sketsa-form.jpg)

## Tabel Rancangan (FormAnggotaPerpustakaan)

| Bagian | Panel | Layout | Isi |
|---|---|---|---|
| Jendela | JFrame | BorderLayout | header, isi, tombol |
| Atas (North) | `headerPanel` | BoxLayout (vertikal) | judul form |
| Tengah (Center) | `isiPanel` | BorderLayout | `formPanel` di North |
| Isian | `formPanel` | GridBagLayout | Data Diri, Kontak, Keanggotaan |
| Jenis anggota | `jenisAnggotaPanel` | BoxLayout (horizontal) | tiga radio button |
| Bawah (South) | `tombolPanel` | FlowLayout (kanan) | Batal, Daftar |

`FormBiodata` memakai susunan yang sama, dengan `jenisKelaminPanel` (BoxLayout) untuk pilihan jenis kelamin.

## Tangkapan Layar

di dalam folder screenshoot

## Eksperimen Praktikum 2

[ISI: tulis apa yang diubah, lalu apa yang terjadi pada tiap tab GaleriLayout saat jendela diperlebar dan ditinggikan.]
Pada praktikum ini, saya mencoba memperbesar ukuran jendela aplikasi GaleriLayout dengan cara melebarkan dan meninggikan jendela. Saya mengamati perubahan susunan komponen pada setiap tab layout.
- FlowLayout: Komponen tersusun berurutan dari kiri ke kanan. Ketika jendela dilebarkan, lebih banyak komponen dapat berada dalam satu baris. Ketika jendela dipersempit, beberapa komponen berpindah ke baris berikutnya.
- GridLayout: Komponen tetap tersusun dalam bentuk baris dan kolom dengan ukuran sel yang sama. Ketika ukuran jendela berubah, ukuran setiap sel ikut menyesuaikan.
- BorderLayout: Komponen tetap berada pada posisi North, South, East, West, dan Center. Ketika jendela diperbesar, bagian Center mendapatkan ruang tambahan.
- GridBagLayout: Komponen menyesuaikan posisi dan ukurannya berdasarkan constraint yang telah ditentukan. Perubahan ukuran jendela dapat memengaruhi ruang yang diterima setiap komponen.

## Eksperimen Praktikum 4

[ISI: tulis apa yang diubah (misalnya weightx, fill, posisi formPanel), lalu hasil yang dilihat sendiri.]
Pada praktikum ini, saya mengubah pengaturan GridBagLayout, terutama nilai weightx, pengaturan fill, dan posisi formPanel.
- Mengubah Weight X: Ketika nilai weightx diatur menjadi 1.0 pada kolom isian, kolom tersebut mendapatkan ruang horizontal tambahan ketika jendela dilebarkan.
- Mengubah Fill: Ketika menggunakan Fill Horizontal, komponen isian melebar mengikuti ruang yang tersedia di dalam sel.
- Mengubah posisi formPanel: Ketika formPanel ditempatkan pada bagian North di dalam isiPanel yang menggunakan BorderLayout, form tetap berada di bagian atas meskipun jendela ditinggikan.

## Penilaian Teman — Tahap 4

| No. | Pemeriksaan | Hasil |
|---|---|---|
| 1 | Label singkat, jelas, dan sejajar | Isi setelah pemeriksaan |
| 2 | Isian dikelompokkan dengan judul bagian | Isi setelah pemeriksaan |
| 3 | Placeholder digunakan untuk isian yang memiliki format | Isi setelah pemeriksaan |
| 4 | Komponen sesuai jenis data | Isi setelah pemeriksaan |
| 5 | Tombol utama berada di kanan bawah | Isi setelah pemeriksaan |
| 6 | Jarak antar komponen konsisten | Isi setelah pemeriksaan |
| 7 | Form tetap rapi saat jendela diubah ukurannya | Isi setelah pemeriksaan |
| 8 | Form menggunakan JFrame Form dan layout manager | Isi setelah pemeriksaan |

**Saran dari teman ([Khusnul]):** [tampilan sebelumnya sangat berantakan dan dissesuaikan lagi karena banyak komponen yang menmpel]

## Pertanyaan Refleksi

1.Mengapa Null Layout dan Absolute Layout sebaiknya dihindari?

Null Layout dan Absolute Layout mengharuskan posisi serta ukuran komponen diatur secara manual. Akibatnya, komponen dapat bertumpuk atau terpotong ketika ukuran jendela atau tampilan berubah. Layout manager membantu mengatur komponen secara lebih fleksibel.

2.Jelaskan perbedaan perilaku FlowLayout dan GridLayout saat jendela dilebarkan.

FlowLayout menyusun komponen berurutan dan dapat memindahkan komponen ke baris berikutnya ketika ruang tidak mencukupi. GridLayout membagi ruang menjadi sel dengan ukuran seragam sehingga komponen ikut menyesuaikan ukuran sel.

3.Apa fungsi Weight X dan Fill pada constraint GridBagLayout?

Weight X menentukan pembagian ruang horizontal tambahan untuk komponen. Fill menentukan apakah komponen mengisi ruang yang tersedia di dalam sel. Pengaturan Weight X sebesar 1.0 dan Fill Horizontal pada kolom isian membantu kolom isian melebar ketika jendela diperlebar.

4.Mengapa formPanel dibungkus isiPanel dan diletakkan di North?

Menurut rancangan Praktikum 4, isiPanel menggunakan BorderLayout dan formPanel ditempatkan di North. Susunan ini membantu baris form tetap berada di bagian atas ketika jendela ditinggikan, sehingga ruang tambahan tidak membuat seluruh form tersebar ke bawah.

5. Sebutkan dua prinsip desain yang diterapkan pada Form Anggota Perpustakaan dan tunjukkan buktinya.

- **Kedekatan:** isian dikelompokkan di bawah judul "Data Diri", "Kontak", dan "Keanggotaan", dengan jarak 12 piksel di atas judul Kontak dan Keanggotaan.
- **Keselarasan:** semua label rata kiri di kolom 0 dan semua isian mulai di garis yang sama di kolom 1 pada satu GridBagLayout.

## Deklarasi Penggunaan AI

Saya menggunakan ChatGPT untuk panduan NetBeans GUI Builder dan menggerjakan revisi secara bertahap

## Referensi

1. Modul Praktikum PBO 2 Pertemuan 4.
2. https://docs.oracle.com/javase/tutorial/uiswing/layout/
3. https://docs.oracle.com/javase/tutorial/uiswing/layout/gridbag.html
