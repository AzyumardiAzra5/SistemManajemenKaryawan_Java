package model;

import java.util.ArrayList;

public class DataStore {
    // Data Admin
    private static final ArrayList<Admin> daftarAdmin = new ArrayList<>();

    // Data Karyawan (diinput oleh admin)
    private static final ArrayList<Karyawan> daftarKaryawan = new ArrayList<>();

    static {
        daftarAdmin.add(new Admin("admin", "admin123"));
    }

    // ADMIN
    public static Admin loginAdmin(String username, String password) {
        for (Admin a : daftarAdmin) {
            if (a.getUsername().equals(username) && a.getPassword().equals(password)) {
                return a;
            }
        }
        return null;
    }

    // KARYAWAN
    public static void tambahKaryawan(Karyawan k) {
        daftarKaryawan.add(k);
    }

    public static ArrayList<Karyawan> getDaftarKaryawan() {
        return daftarKaryawan;
    }

    public static Karyawan loginKaryawan(String nik, String password) {
        for (Karyawan k : daftarKaryawan) {
            if (k.getNik().equals(nik) && k.getPassword().equals(password)) {
                return k;
            }
        }
        return null;
    }

    public static void clearKaryawan() {
        daftarKaryawan.clear();
    }

    // Cari karyawan berdasarkan NIK
    public static Karyawan cariKaryawanByNik(String nik) {
        for (Karyawan k : daftarKaryawan) {
            if (k.getNik().equals(nik)) {
                return k;
            }
        }
        return null;
    }

    // Cek apakah NIK sudah dipakai karyawan lain (selain karyawan yang sedang diedit)
    public static boolean nikSudahDipakai(String nik, Karyawan kecuali) {
        for (Karyawan k : daftarKaryawan) {
            if (k.getNik().equals(nik) && k != kecuali) {
                return true;
            }
        }
        return false;
    }

    // Hapus karyawan (Admin - bagian dari CRUD)
    public static boolean hapusKaryawan(Karyawan k) {
        return daftarKaryawan.remove(k);
    }

    // Update data karyawan (Admin - bagian dari CRUD, juga dipakai saat karyawan edit biodata sendiri)
    public static void updateKaryawan(Karyawan target, String nik, String nama, String jabatan, String alamat) {
        target.setNik(nik);
        target.setNama(nama);
        target.setJabatan(jabatan);
        target.setAlamat(alamat);
    }
}
