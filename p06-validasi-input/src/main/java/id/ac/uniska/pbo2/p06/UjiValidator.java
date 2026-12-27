package id.ac.uniska.pbo2.p06;

/** Uji aturan Validator. Jalankan dengan Shift+F6. */
public class UjiValidator {

    private static int gagal = 0;

    public static void main(String[] args) {
        uji("nama 'Azahari Faisal'", Validator.nama("Azahari Faisal"), true);
        uji("nama ''", Validator.nama(""), false);
        uji("nama 'Faisal 2'", Validator.nama("Faisal 2"), false);
        uji("npm '2410010565'", Validator.npm("2410010565"), true);
        uji("npm '24100'", Validator.npm("24100"), false);
        uji("npm '24100105AB'", Validator.npm("24100105AB"), false);
        uji("email 'nama@contoh.com'", Validator.email("nama@contoh.com"), true);
        uji("email 'nama@contoh'", Validator.email("nama@contoh"), false);
        uji("email ''", Validator.email(""), false);
        uji("telepon '081234567890'", Validator.telepon("081234567890"), true);
        uji("telepon '08123'", Validator.telepon("08123"), false);
        uji("telepon '08123abc4567'", Validator.telepon("08123abc4567"), false);
        uji("telepon '08123456789012'", Validator.telepon("08123456789012"), false);
        uji("programStudi 1", Validator.programStudi(1), true);
        uji("programStudi 0", Validator.programStudi(0), false);
        System.out.println("Jumlah uji gagal: " + gagal);
    }

    private static void uji(String nama, String pesan, boolean harusValid) {
        boolean lulus = pesan.isEmpty() == harusValid;
        if (!lulus) {
            gagal++;
        }
        System.out.println((lulus ? "LULUS  " : "GAGAL  ") + nama + "  " + pesan);
    }
}
