package model;

public class Karyawan extends Perusahaan {
    private String nik;
    private String nama;
    private String jabatan;
    private String alamat;
    private String password;

    // Constructor 1
    public Karyawan() {
        super();
    }

    // Constructor 2
    public Karyawan(String nik, String nama, String jabatan, String alamat, String password) {
        super();
        this.nik = nik;
        this.nama = nama;
        this.jabatan = jabatan;
        this.alamat = alamat;
        this.password = password;
    }

    // Getter & Setter
    public String getNik() { return nik; }
    public void setNik(String nik) { this.nik = nik; }

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public String getJabatan() { return jabatan; }
    public void setJabatan(String jabatan) { this.jabatan = jabatan; }

    public String getAlamat() { return alamat; }
    public void setAlamat(String alamat) { this.alamat = alamat; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
