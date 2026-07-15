package model;

public class Perusahaan {
    // Nama perusahaan sudah tertanam otomatis di sistem.
    // Tidak diatur lagi oleh admin (halaman Setup Perusahaan dihapus).
    private static final String namaPerusahaan = "PT Long Rich Indonesia";

    // Constructor Default
    public Perusahaan() {}

    // Getter Static
    public static String getNamaPerusahaan() {
        return namaPerusahaan;
    }
}