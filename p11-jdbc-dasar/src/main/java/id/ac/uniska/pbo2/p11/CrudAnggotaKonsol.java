package id.ac.uniska.pbo2.p11;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.NoSuchElementException;
import java.util.Scanner;
import java.util.regex.Pattern;

/**
 * Latihan mandiri Pertemuan 11: CRUD tabel anggota lewat menu console.
 * Semua query memakai PreparedStatement; Connection, PreparedStatement, dan ResultSet
 * dibuka dengan try-with-resources sehingga selalu ditutup otomatis.
 */
public class CrudAnggotaKonsol {

    // Kode kesalahan MySQL
    private static final int ERR_DUPLIKAT = 1062;
    private static final int ERR_FOREIGN_KEY = 1451;

    // Anggota uji sesuai modul, dan anggota yang sudah punya data peminjaman
    private static final String NPM_UJI = "2410099999";
    private static final String NPM_BERPEMINJAMAN = "2410010001";

    private static final String GARIS_TEBAL = "=".repeat(72);
    private static final String GARIS_TIPIS = "-".repeat(72);
    private static final Pattern POLA_NPM = Pattern.compile("\\d{10}");
    private static final Pattern POLA_EMAIL = Pattern.compile("[^@\\s]+@[^@\\s]+\\.[^@\\s]+");
    private static final Scanner MASUKAN = new Scanner(System.in);

    // ------------------------------------------------------------------
    // Operasi CRUD (akses data)
    // ------------------------------------------------------------------

    /** CREATE: menyimpan anggota baru dan mengembalikan id yang dibuat MySQL. */
    static int tambah(String npm, String nama, String prodi, String email) throws SQLException {
        String sql = "INSERT INTO anggota (npm, nama, prodi, email) VALUES (?, ?, ?, ?)";
        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, npm);
            ps.setString(2, nama);
            ps.setString(3, prodi);
            if (email == null) {
                ps.setNull(4, Types.VARCHAR);
            } else {
                ps.setString(4, email);
            }
            ps.executeUpdate();
            try (ResultSet kunci = ps.getGeneratedKeys()) {
                kunci.next();
                int id = kunci.getInt(1);
                System.out.println("[BERHASIL] Anggota disimpan dengan ID " + id + ".");
                return id;
            }
        }
    }

    /** READ: menampilkan NPM, nama, dan prodi seluruh anggota, urut NPM. */
    static int tampilkanSemua() throws SQLException {
        String sql = "SELECT npm, nama, prodi FROM anggota ORDER BY npm";
        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            return cetakTabel(rs);
        }
    }

    /** READ dengan parameter: mencari anggota yang namanya mengandung kata tertentu. */
    static int cariNama(String kata) throws SQLException {
        String sql = "SELECT npm, nama, prodi FROM anggota WHERE nama LIKE ? ORDER BY npm";
        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + kata + "%");
            try (ResultSet rs = ps.executeQuery()) {
                return cetakTabel(rs);
            }
        }
    }

    /** UPDATE: mengubah email berdasarkan NPM dan mencetak jumlah baris terpengaruh. */
    static int ubahEmail(String npm, String emailBaru) throws SQLException {
        String sql = "UPDATE anggota SET email = ? WHERE npm = ?";
        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            if (emailBaru == null) {
                ps.setNull(1, Types.VARCHAR);
            } else {
                ps.setString(1, emailBaru);
            }
            ps.setString(2, npm);
            int baris = ps.executeUpdate();
            System.out.println("Baris terpengaruh: " + baris);
            if (baris > 0) {
                System.out.println("[BERHASIL] Email anggota " + npm + " diubah.");
            } else {
                System.out.println("[INFO] Tidak ada anggota dengan NPM " + npm + ".");
            }
            return baris;
        }
    }

    /** DELETE: menghapus anggota berdasarkan NPM. */
    static int hapusNpm(String npm) throws SQLException {
        String sql = "DELETE FROM anggota WHERE npm = ?";
        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, npm);
            int baris = ps.executeUpdate();
            System.out.println("Baris terpengaruh: " + baris);
            if (baris > 0) {
                System.out.println("[BERHASIL] Anggota dengan NPM " + npm + " dihapus.");
            } else {
                System.out.println("[INFO] Tidak ada anggota dengan NPM " + npm + ".");
            }
            return baris;
        }
    }

    // ------------------------------------------------------------------
    // Tampilan console
    // ------------------------------------------------------------------

    /** Mencetak hasil SELECT (npm, nama, prodi) sebagai tabel teks. ResultSet ditutup oleh pemanggil. */
    private static int cetakTabel(ResultSet rs) throws SQLException {
        String pemisah = "+" + "-".repeat(12) + "+" + "-".repeat(32) + "+" + "-".repeat(24) + "+";
        System.out.println(pemisah);
        System.out.printf("| %-10s | %-30s | %-22s |%n", "NPM", "NAMA", "PRODI");
        System.out.println(pemisah);
        int jumlah = 0;
        while (rs.next()) {
            System.out.printf("| %-10s | %-30s | %-22s |%n",
                    rs.getString("npm"), potong(rs.getString("nama"), 30),
                    potong(rs.getString("prodi"), 22));
            jumlah++;
        }
        if (jumlah == 0) {
            System.out.printf("| %-70s |%n", "(tidak ada data)");
        }
        System.out.println(pemisah);
        System.out.println("Total: " + jumlah + " anggota");
        return jumlah;
    }

    private static String potong(String teks, int maks) {
        if (teks == null) {
            return "";
        }
        return teks.length() <= maks ? teks : teks.substring(0, maks - 3) + "...";
    }

    private static void tampilkanHeader() {
        System.out.println(GARIS_TEBAL);
        System.out.println("  SISTEM INFORMASI PERPUSTAKAAN - MANAJEMEN ANGGOTA");
        System.out.println("  PBO 2 Pertemuan 11: Akses Database dengan JDBC");
        System.out.println(GARIS_TEBAL);
    }

    private static void tampilkanMenu() {
        System.out.println();
        System.out.println(GARIS_TEBAL);
        System.out.println("  MENU UTAMA");
        System.out.println(GARIS_TIPIS);
        System.out.println("  1. Tambah anggota");
        System.out.println("  2. Tampilkan semua anggota");
        System.out.println("  3. Cari anggota berdasarkan nama");
        System.out.println("  4. Ubah email anggota (berdasarkan NPM)");
        System.out.println("  5. Hapus anggota (berdasarkan NPM)");
        System.out.println(GARIS_TIPIS);
        System.out.println("  6. Jalankan skenario uji modul (NPM " + NPM_UJI + ")");
        System.out.println("  7. Uji hapus anggota yang punya peminjaman (NPM " + NPM_BERPEMINJAMAN + ")");
        System.out.println(GARIS_TIPIS);
        System.out.println("  0. Keluar");
        System.out.println(GARIS_TEBAL);
    }

    private static void judulBagian(String judul) {
        System.out.println();
        System.out.println(GARIS_TIPIS);
        System.out.println("  " + judul);
        System.out.println(GARIS_TIPIS);
    }

    private static void laporkanSql(SQLException e) {
        if (e.getErrorCode() == ERR_DUPLIKAT) {
            System.out.println("[GAGAL] Data ditolak karena duplikat (constraint UNIQUE, mis. NPM sudah terdaftar).");
        } else if (e.getErrorCode() == ERR_FOREIGN_KEY) {
            System.out.println("[GAGAL] Anggota tidak dapat dihapus karena masih dipakai tabel peminjaman (FOREIGN KEY).");
        } else if (e.getSQLState() != null && e.getSQLState().startsWith("08")) {
            System.out.println("[GAGAL] Tidak dapat terhubung ke MySQL. Pastikan Laragon (MySQL) sudah aktif.");
        } else {
            System.out.println("[GAGAL] Kesalahan database.");
        }
        System.out.println("        Pesan MySQL: " + e.getMessage());
    }

    // ------------------------------------------------------------------
    // Input dan validasi
    // ------------------------------------------------------------------

    private static String baca(String petunjuk) {
        System.out.print(petunjuk);
        return MASUKAN.nextLine().trim();
    }

    /** Mengembalikan null jika pengguna mengetik "batal". */
    private static String bacaNpm(String petunjuk) {
        while (true) {
            String npm = baca(petunjuk + " (10 digit, 'batal' = kembali): ");
            if (npm.equalsIgnoreCase("batal")) {
                return null;
            }
            if (POLA_NPM.matcher(npm).matches()) {
                return npm;
            }
            System.out.println("[GAGAL] NPM harus tepat 10 digit angka.");
        }
    }

    /** Mengembalikan null jika pengguna mengetik "batal". */
    private static String bacaTeks(String label, int maks) {
        while (true) {
            String teks = baca(label + " ('batal' = kembali): ");
            if (teks.equalsIgnoreCase("batal")) {
                return null;
            }
            if (teks.isEmpty()) {
                System.out.println("[GAGAL] " + label + " tidak boleh kosong.");
            } else if (teks.length() > maks) {
                System.out.println("[GAGAL] " + label + " maksimal " + maks + " karakter.");
            } else {
                return teks;
            }
        }
    }

    /** Email boleh dikosongkan (disimpan sebagai NULL). */
    private static String bacaEmailOpsional(String petunjuk) {
        while (true) {
            String email = baca(petunjuk);
            if (email.isEmpty()) {
                return null;
            }
            if (email.length() <= 100 && POLA_EMAIL.matcher(email).matches()) {
                return email;
            }
            System.out.println("[GAGAL] Format email tidak valid (maksimal 100 karakter).");
        }
    }

    private static boolean konfirmasi(String pertanyaan) {
        while (true) {
            String jawab = baca(pertanyaan + " (y/n): ");
            if (jawab.equalsIgnoreCase("y")) {
                return true;
            }
            if (jawab.equalsIgnoreCase("n")) {
                return false;
            }
            System.out.println("[GAGAL] Ketik y atau n.");
        }
    }

    // ------------------------------------------------------------------
    // Menu
    // ------------------------------------------------------------------

    private static void menuTambah() {
        judulBagian("TAMBAH ANGGOTA");
        String npm = bacaNpm("NPM");
        if (npm == null) {
            return;
        }
        String nama = bacaTeks("Nama", 100);
        if (nama == null) {
            return;
        }
        String prodi = bacaTeks("Prodi", 50);
        if (prodi == null) {
            return;
        }
        String email = bacaEmailOpsional("Email (kosongkan jika tidak ada): ");
        try {
            tambah(npm, nama, prodi, email);
        } catch (SQLException e) {
            laporkanSql(e);
        }
    }

    private static void menuTampilkan() {
        judulBagian("DAFTAR SEMUA ANGGOTA (urut NPM)");
        try {
            tampilkanSemua();
        } catch (SQLException e) {
            laporkanSql(e);
        }
    }

    private static void menuCari() {
        judulBagian("CARI ANGGOTA BERDASARKAN NAMA");
        String kata = bacaTeks("Kata kunci nama", 100);
        if (kata == null) {
            return;
        }
        try {
            cariNama(kata);
        } catch (SQLException e) {
            laporkanSql(e);
        }
    }

    private static void menuUbahEmail() {
        judulBagian("UBAH EMAIL ANGGOTA");
        String npm = bacaNpm("NPM anggota");
        if (npm == null) {
            return;
        }
        String email = bacaEmailOpsional("Email baru (kosongkan untuk menghapus email / NULL): ");
        try {
            ubahEmail(npm, email);
        } catch (SQLException e) {
            laporkanSql(e);
        }
    }

    private static void menuHapus() {
        judulBagian("HAPUS ANGGOTA");
        String npm = bacaNpm("NPM anggota yang dihapus");
        if (npm == null) {
            return;
        }
        if (!konfirmasi("Yakin menghapus anggota dengan NPM " + npm + "?")) {
            System.out.println("[INFO] Penghapusan dibatalkan.");
            return;
        }
        try {
            hapusNpm(npm);
        } catch (SQLException e) {
            laporkanSql(e);
        }
    }

    /** Skenario modul: tambah anggota uji, cari, ubah email, lalu hapus kembali. */
    private static void jalankanSkenarioModul() {
        judulBagian("SKENARIO UJI MODUL (NPM " + NPM_UJI + ")");
        try {
            System.out.println("Langkah 1 - Tambah anggota uji");
            tambah(NPM_UJI, "Anggota Uji", "Teknik Informatika", "uji@contoh.com");
            System.out.println("\nLangkah 2 - Cari nama \"Uji\"");
            cariNama("Uji");
            System.out.println("\nLangkah 3 - Ubah email");
            ubahEmail(NPM_UJI, "uji.baru@contoh.com");
            System.out.println("\nLangkah 4 - Hapus anggota uji kembali");
            hapusNpm(NPM_UJI);
            System.out.println("\nLangkah 5 - Daftar anggota setelah pembersihan");
            tampilkanSemua();
        } catch (SQLException e) {
            laporkanSql(e);
            System.out.println("[INFO] Jika anggota uji tertinggal, hapus lewat menu 5 (NPM " + NPM_UJI + ").");
        }
    }

    /** Menunjukkan penolakan FOREIGN KEY: anggota ini punya riwayat di tabel peminjaman. */
    private static void ujiHapusBerPeminjaman() {
        judulBagian("UJI FOREIGN KEY: HAPUS NPM " + NPM_BERPEMINJAMAN);
        System.out.println("Anggota ini tercatat di tabel peminjaman. MySQL seharusnya menolak.");
        try {
            hapusNpm(NPM_BERPEMINJAMAN);
        } catch (SQLException e) {
            laporkanSql(e);
        }
    }

    public static void main(String[] args) {
        tampilkanHeader();
        boolean jalan = true;
        try {
            while (jalan) {
                tampilkanMenu();
                String pilihan = baca("Pilih menu [0-7]: ");
                try {
                    switch (pilihan) {
                        case "1" -> menuTambah();
                        case "2" -> menuTampilkan();
                        case "3" -> menuCari();
                        case "4" -> menuUbahEmail();
                        case "5" -> menuHapus();
                        case "6" -> jalankanSkenarioModul();
                        case "7" -> ujiHapusBerPeminjaman();
                        case "0" -> jalan = false;
                        default -> System.out.println("[GAGAL] Pilihan tidak valid. Masukkan angka 0 sampai 7.");
                    }
                } catch (IllegalStateException e) {
                    // Berasal dari KoneksiDatabase, mis. config.properties tidak ditemukan
                    System.out.println("[GAGAL] " + e.getMessage());
                }
                if (jalan) {
                    baca("\nTekan ENTER untuk kembali ke menu utama...");
                }
            }
        } catch (NoSuchElementException e) {
            System.out.println("\n[INFO] Input berakhir. Program ditutup.");
        }
        System.out.println();
        System.out.println(GARIS_TEBAL);
        System.out.println("  Terima kasih. Program selesai.");
        System.out.println(GARIS_TEBAL);
    }
}
