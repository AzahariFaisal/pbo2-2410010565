package id.ac.uniska.pbo2.siperpus.model;

/** Rekap jumlah peminjaman dan total denda satu buku pada rentang tanggal tertentu. */
public record RekapBuku(String kode, String judul, int jumlahPinjam, long totalDenda) {
}
