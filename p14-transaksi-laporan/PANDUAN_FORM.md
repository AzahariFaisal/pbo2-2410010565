# Panduan cadangan membuat 3 form lewat NetBeans GUI Builder

Gunakan HANYA jika tab Design gagal membuka salah satu .form bawaan proyek (PanelPeminjaman, PanelLaporan, JendelaUtama).
Hapus pasangan .form dan .java yang bermasalah lalu buat ulang dengan langkah berikut. Kode pendukung lain sudah ada di proyek.

Urutan: PanelPeminjaman, PanelLaporan, lalu JendelaUtama. Paket untuk semuanya: id.ac.uniska.pbo2.siperpus.view.

## BAGIAN 1. PanelPeminjaman (JPanel Form)

Desain (sesuai modul, Praktikum 5):
1. Panel: Empty Border 12,12,12,12; Border Layout, Vertical Gap 16.
2. `atasPanel` (North): Border Layout, Vertical Gap 6. Isi: JLabel `peminjamanBaruLabel` (text "Peminjaman baru") di North,
   JPanel `formPanel` (Grid Bag Layout) di Center.
3. `formPanel` baris 0: `anggotaLabel` ("Anggota"), `anggotaCombo` (Fill Horizontal, Weight X 1),
   `tanggalPinjamLabel` ("Tanggal pinjam"), `tanggalPinjamField`.
   Baris 1: `bukuLabel` ("Buku"), `bukuCombo`, dan `pinjamButton` ("Pinjam") di kolom 3.
4. `tengahPanel` (Center): Border Layout, Vertical Gap 6. Isi: JLabel `belumKembaliLabel` ("Buku yang belum dikembalikan") di North,
   JScrollPane dengan JTable `peminjamanTable` di Center (Properties > model > Custom code: `model`),
   dan `bawahPanel` di South.
5. `bawahPanel`: Border Layout, Vertical Gap 8. Isi: `kembaliPanel` (Flow Layout, Alignment Left) berisi
   `tanggalKembaliLabel` ("Tanggal kembali"), `tanggalKembaliField`, `kembalikanButton` ("Kembalikan", Properties > enabled TIDAK dicentang);
   serta `statusLabel` (text " ").
6. Combo Box: tab Code > Type Parameters `<Anggota>` dan `<Buku>`; Properties > model > Custom code
   `new javax.swing.DefaultComboBoxModel<>()`. Tombol Pinjam dan Kembalikan TIDAK diberi event.

Tab Source: atribut dan konstruktor dari modul hlm. 9 (sebelum initComponents dibuat `model`), lalu tempel method berikut
(diturunkan dari pemakaian di PeminjamanController; modul tidak mencetaknya):

    private final BarisLaporanTableModel model = new BarisLaporanTableModel();

    public PanelPeminjaman() {
        initComponents();
        peminjamanBaruLabel.putClientProperty("FlatLaf.styleClass", "h4");
        belumKembaliLabel.putClientProperty("FlatLaf.styleClass", "h4");
        anggotaCombo.setRenderer(new PenampilPilihan());
        bukuCombo.setRenderer(new PenampilPilihan());
        tanggalPinjamField.putClientProperty("JTextField.placeholderText", "dd/mm/yyyy");
        tanggalKembaliField.putClientProperty("JTextField.placeholderText", "dd/mm/yyyy");
        peminjamanTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        peminjamanTable.setDefaultRenderer(Long.class, new RupiahRenderer());
        peminjamanTable.getColumnModel().getColumn(0).setPreferredWidth(40);
        peminjamanTable.getColumnModel().getColumn(4).setPreferredWidth(220);
        peminjamanTable.getSelectionModel().addListSelectionListener(
                e -> kembalikanButton.setEnabled(peminjamanTable.getSelectedRow() >= 0));
    }

    public JButton getPinjamButton() { return pinjamButton; }
    public JButton getKembalikanButton() { return kembalikanButton; }

    /** Mengisi kedua kolom tanggal dengan nilai awal, biasanya hari ini. */
    public void setTanggal(String tanggal) {
        tanggalPinjamField.setText(tanggal);
        tanggalKembaliField.setText(tanggal);
    }

    public String getTanggalPinjam() { return tanggalPinjamField.getText(); }
    public String getTanggalKembali() { return tanggalKembaliField.getText(); }

    public void tampilkanPilihan(List<Anggota> anggota, List<Buku> buku) {
        anggotaCombo.setModel(new DefaultComboBoxModel<>(anggota.toArray(new Anggota[0])));
        bukuCombo.setModel(new DefaultComboBoxModel<>(buku.toArray(new Buku[0])));
    }

    public Anggota getAnggotaTerpilih() { return (Anggota) anggotaCombo.getSelectedItem(); }
    public Buku getBukuTerpilih() { return (Buku) bukuCombo.getSelectedItem(); }

    public void tampilkanPeminjamanAktif(List<BarisLaporan> data, LocalDate acuan) {
        model.setData(data, acuan);
        statusLabel.setText(data.size() + " buku belum dikembalikan");
        kembalikanButton.setEnabled(peminjamanTable.getSelectedRow() >= 0);
    }

    public BarisLaporan getPeminjamanTerpilih() {
        int baris = peminjamanTable.getSelectedRow();
        return baris < 0 ? null : model.get(peminjamanTable.convertRowIndexToModel(baris));
    }

    public void tampilkanInfo(String pesan) { statusLabel.setText(pesan); }

    public void tampilkanPeringatan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Periksa Isian", JOptionPane.WARNING_MESSAGE);
    }

    public void tampilkanKesalahan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Tidak Dapat Diproses", JOptionPane.ERROR_MESSAGE);
    }

    public boolean konfirmasi(String pertanyaan) {
        return JOptionPane.showConfirmDialog(this, pertanyaan, "Konfirmasi",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION;
    }

    /** Teks pilihan combo: "NPM  Nama" untuk Anggota, "Kode  Judul (stok n)" untuk Buku. */
    private static class PenampilPilihan extends DefaultListCellRenderer {
        @Override
        public Component getListCellRendererComponent(JList<?> list, Object nilai, int indeks,
                boolean dipilih, boolean fokus) {
            if (nilai instanceof Anggota a) {
                nilai = a.npm() + "  " + a.nama();
            } else if (nilai instanceof Buku b) {
                nilai = b.kode() + "  " + b.judul() + " (stok " + b.stok() + ")";
            }
            return super.getListCellRendererComponent(list, nilai, indeks, dipilih, fokus);
        }
    }

Import (Ctrl+Shift+I): java.awt.Component, java.time.LocalDate, java.util.List, javax.swing.*, dan model Anggota, Buku, BarisLaporan.


## BAGIAN 2. JendelaUtama (JFrame Form)

Langkah dari modul (Praktikum 6):
1. New > JFrame Form `JendelaUtama`. Seret Tabbed Pane ke Center, beri nama `halamanTab` (tab TIDAK dibuat di Design).
2. Seret Menu Bar. Menu File (mnemonic F) berisi `keluarItem` (accelerator Ctrl+Q). Menu Bantuan (mnemonic B) berisi `tentangItem`.
3. Event: `halamanTab` > stateChanged; `keluarItem` dan `tentangItem` > actionPerformed.
4. Ganti konstruktor bawaan dan HAPUS method main (aplikasi dijalankan dari AplikasiSiPerpus).

Atribut, konstruktor, dan isi event (dari modul hlm. 11-12):

    private final List<Runnable> aksiSaatDibuka = new ArrayList<>();

    public JendelaUtama(String judul) {
        initComponents();
        setTitle(judul);
        setSize(1100, 640);
        setLocationRelativeTo(null);
    }

    // di dalam halamanTabStateChanged
    int indeks = halamanTab.getSelectedIndex();
    if (indeks >= 0 && indeks < aksiSaatDibuka.size()) {
        aksiSaatDibuka.get(indeks).run();
    }

    // di dalam keluarItemActionPerformed
    dispatchEvent(new WindowEvent(this, WindowEvent.WINDOW_CLOSING));

    // di dalam tentangItemActionPerformed
    JOptionPane.showMessageDialog(this,
            "SiPerpus\nContoh proyek Pemrograman Berbasis Objek 2\nUNISKA Banjarmasin",
            "Tentang", JOptionPane.INFORMATION_MESSAGE);

    public void tambahHalaman(String judul, JPanel panel, Runnable saatDibuka) {
        aksiSaatDibuka.add(saatDibuka);
        halamanTab.addTab(judul, panel);
    }

Import: java.awt.event.WindowEvent, java.util.ArrayList, java.util.List, javax.swing.JOptionPane, javax.swing.JPanel.

## BAGIAN 3. PanelLaporan (Tugas 2)

PanelLaporan.form hanya boleh dibuat lewat tab Design. Berkas ini berisi langkah klik dan kode yang ditempel
di tab Source SETELAH desain selesai.

## A. Pastikan dulu (dari praktikum di kelas)
model/RekapBuku, model/BarisLaporan, model/StatusPeminjaman, dao/LaporanDao, dao/jdbc/LaporanDaoJdbc,
util/Format, view/BarisLaporanTableModel, view/RupiahRenderer sudah ada. Jika belum, kerjakan dulu.

## B. Desain di tab Design (New > Java GUI Forms > JPanel Form, nama PanelLaporan, paket ...siperpus.view)
1. Panel: Border > Empty Border 12,12,12,12. Layout: Border Layout, Vertical Gap 8.
2. Seret JPanel ke North, nama `penyaringPanel`, layout Flow Layout, Alignment Left.
   Isi berurutan: JLabel `dariLabel` (text "Tanggal pinjam dari"), JTextField `dariField` (columns 9),
   JLabel `sampaiLabel` (text "sampai"), JTextField `sampaiField` (columns 9),
   JLabel `statusLabel` (text "Status"), JComboBox `statusCombo`, JButton `tampilkanButton` (text "Tampilkan").
3. statusCombo: tab Code > Type Parameters = `<StatusPeminjaman>`;
   Properties > model > Custom code: `new javax.swing.DefaultComboBoxModel<>(StatusPeminjaman.values())`
   (tambahkan import id.ac.uniska.pbo2.siperpus.model.StatusPeminjaman lewat Fix Imports).
4. Seret Tabbed Pane ke Center, nama `jenisLaporanTab`. Seret 2 Scroll Pane ke dalamnya (nama
   `peminjamanScroll` dan `rekapScroll`). Judul tab (Properties > TabConstraints > Tab Title):
   "Daftar Peminjaman" dan "Rekap per Buku".
5. Seret JTable ke tiap Scroll Pane: `peminjamanTable` dan `rekapTable`.
   Properties > model > Custom code: `peminjamanModel` dan `rekapModel`.
6. Seret JPanel ke South, nama `bawahPanel`, Border Layout. Di dalamnya:
   JLabel `ringkasanLabel` (text " ") di West/Center, dan JPanel (Flow Layout Right) berisi
   JButton `eksporButton` (text "Ekspor CSV") dan JButton `cetakButton` (text "Cetak") di East.
7. JANGAN beri event pada tombol di Design; listener dipasang oleh LaporanController.

## C. Tab Source: tempel di atas `// Variables declaration`
Atribut (sebelum konstruktor), dibuat sebelum initComponents():

    private final BarisLaporanTableModel peminjamanModel = new BarisLaporanTableModel();
    private final RekapBukuTableModel rekapModel = new RekapBukuTableModel();

Konstruktor:

    public PanelLaporan() {
        initComponents();
        dariField.putClientProperty("JTextField.placeholderText", "dd/mm/yyyy");
        sampaiField.putClientProperty("JTextField.placeholderText", "dd/mm/yyyy");
        peminjamanTable.setDefaultRenderer(Long.class, new RupiahRenderer());
        peminjamanTable.getColumnModel().getColumn(0).setPreferredWidth(40);
        peminjamanTable.getColumnModel().getColumn(4).setPreferredWidth(200);
        rekapTable.setDefaultRenderer(Long.class, new RupiahRenderer());
        rekapTable.getColumnModel().getColumn(1).setPreferredWidth(280);
    }

Method yang dipanggil LaporanController (nama diturunkan dari controller di modul; modul tidak mencetak isinya):

    public JButton getTampilkanButton() { return tampilkanButton; }
    public JButton getEksporButton() { return eksporButton; }
    public JButton getCetakButton() { return cetakButton; }
    public String getDari() { return dariField.getText(); }
    public String getSampai() { return sampaiField.getText(); }
    public StatusPeminjaman getStatus() { return (StatusPeminjaman) statusCombo.getSelectedItem(); }

    public void setRentang(String dari, String sampai) {
        dariField.setText(dari);
        sampaiField.setText(sampai);
    }

    public void tampilkanLaporan(List<BarisLaporan> peminjaman, List<RekapBuku> rekap, LocalDate acuan) {
        // SESUAIKAN dengan method milik BarisLaporanTableModel Anda (modul tidak mencetak kelas ini).
        peminjamanModel.setData(peminjaman, acuan);
        rekapModel.setData(rekap);
    }

    public void tampilkanRingkasan(String teks) { ringkasanLabel.setText(teks); }

    public void tampilkanPeringatan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Periksa Isian", JOptionPane.WARNING_MESSAGE);
    }

    public void tampilkanKesalahan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Tidak Dapat Diproses", JOptionPane.ERROR_MESSAGE);
    }

    public void tampilkanInfo(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Informasi", JOptionPane.INFORMATION_MESSAGE);
    }

    public String getJudulLaporanAktif() {
        return jenisLaporanTab.getTitleAt(jenisLaporanTab.getSelectedIndex());
    }

    public TableModel getModelAktif() {
        return jenisLaporanTab.getSelectedIndex() == 0 ? peminjamanTable.getModel() : rekapTable.getModel();
    }

    /** Mengembalikan null jika pengguna membatalkan. */
    public Path pilihFileCsv(String namaAwal) {
        JFileChooser pemilih = new JFileChooser();
        pemilih.setFileFilter(new FileNameExtensionFilter("File CSV (*.csv)", "csv"));
        pemilih.setSelectedFile(new File(namaAwal));
        if (pemilih.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) {
            return null;
        }
        File file = pemilih.getSelectedFile();
        if (!file.getName().toLowerCase().endsWith(".csv")) {
            file = new File(file.getParentFile(), file.getName() + ".csv");
        }
        return file.toPath();
    }

    /** true jika dicetak, false jika dibatalkan. */
    public boolean cetakTabelAktif(String judul) throws PrinterException {
        JTable tabel = jenisLaporanTab.getSelectedIndex() == 0 ? peminjamanTable : rekapTable;
        return tabel.print(JTable.PrintMode.FIT_WIDTH, new MessageFormat(judul),
                new MessageFormat("Halaman {0}"));
    }

Import yang dibutuhkan (Ctrl+Shift+I): java.awt.print.PrinterException, java.io.File, java.nio.file.Path,
java.text.MessageFormat, java.time.LocalDate, java.util.List, javax.swing.*, javax.swing.filechooser.FileNameExtensionFilter,
javax.swing.table.TableModel, dan model.BarisLaporan, model.RekapBuku, model.StatusPeminjaman.

## D. Aktifkan di AplikasiSiPerpus
Hapus tanda komentar pada import dan tiga baris PanelLaporan/LaporanController (lihat modul hlm. 12-13).
