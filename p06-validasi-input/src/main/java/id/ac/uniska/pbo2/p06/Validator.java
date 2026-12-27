package id.ac.uniska.pbo2.p06;

/** Aturan validasi. Setiap method mengembalikan pesan kesalahan, atau "" jika valid. */
public final class Validator {

    private Validator() {
    }

    public static String nama(String nilai) {
        if (nilai.isBlank()) {
            return "Nama harus diisi.";
        }
        if (nilai.chars().anyMatch(Character::isDigit)) {
            return "Nama tidak boleh berisi angka.";
        }
        return "";
    }

    public static String npm(String nilai) {
        if (nilai.isBlank()) {
            return "NPM harus diisi.";
        }
        return nilai.matches("\\d{10}") ? "" : "NPM harus 10 digit angka.";
    }

    public static String email(String nilai) {
        if (nilai.isBlank()) {
            return "Email harus diisi.";
        }
        return nilai.matches("[A-Za-z0-9+_.-]+@[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)+")
                ? "" : "Format email: nama@contoh.com";
    }

    public static String telepon(String nilai) {
        if (nilai.isBlank()) {
            return "Nomor HP harus diisi.";
        }
        return nilai.matches("\\d{10,13}") ? "" : "Nomor HP harus 10-13 digit angka.";
    }

    public static String programStudi(int indeksTerpilih) {
        return indeksTerpilih > 0 ? "" : "Pilih program studi.";
    }
}
