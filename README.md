# Sistem Manajemen Data Karyawan

Aplikasi desktop berbasis Java Swing untuk mengelola data karyawan perusahaan, dengan dua role login: **Admin** dan **Karyawan**. Proyek ini dikembangkan untuk mata kuliah Pemrograman Berorientasi Objek (PBO), dengan penerapan inheritance (class `Karyawan` merupakan subclass dari `Perusahaan`).

## Fitur

- Login dua role: **Admin** dan **Karyawan** (dengan toggle pemilihan role)
- Admin: input data karyawan, lihat laporan/tabel data karyawan
- Karyawan: lihat profil data diri sendiri
- Navigasi antar halaman menggunakan `CardLayout`

## Struktur Proyek

```
src/
├── main/
│   └── main.java                # Entry point aplikasi
├── model/
│   ├── Admin.java                 # Model akun admin
│   ├── Perusahaan.java              # Superclass data perusahaan
│   ├── Karyawan.java                 # Subclass Perusahaan: data karyawan
│   └── DataStore.java                  # Penyimpanan data sementara (in-memory)
└── view/
    ├── Login.java                       # Halaman login (pilih role Admin/Karyawan)
    ├── HeaderBar.java                     # Komponen header/navbar
    ├── InputKaryawan.java                  # Form input data karyawan (Admin)
    ├── TabelLaporan.java                     # Tabel laporan data karyawan (Admin)
    └── ProfilKaryawan.java                    # Halaman profil karyawan (Karyawan)
```

## Cara Menjalankan

1. Clone repository ini:
   ```bash
   git clone <URL_REPO_INI>
   cd Sistem_Manajemen_Karyawan
   ```

2. Compile seluruh file `.java`:
   ```bash
   javac -d bin $(find src -name "*.java")
   ```

3. Jalankan aplikasi:
   ```bash
   java -cp bin main.main
   ```

   Atau buka langsung project ini di IDE (Eclipse/IntelliJ/NetBeans) dan jalankan `main.java`.

## Catatan

Data pada aplikasi ini disimpan sementara di memori (`DataStore.java`) selama aplikasi berjalan, sehingga data akan reset setiap kali aplikasi ditutup dan dijalankan ulang.

## Teknologi

- Java
- Java Swing (GUI)

## Mata Kuliah

Pemrograman Berorientasi Objek (PBO) — Teknik Informatika, Universitas Kuningan
