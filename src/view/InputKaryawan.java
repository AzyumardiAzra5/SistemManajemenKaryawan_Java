package view;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import main.main;
import model.DataStore;
import model.Karyawan;

public class InputKaryawan extends JPanel {
    private JTextField txtNik, txtNama, txtAlamat;
    private JPasswordField txtPassword;
    private JComboBox<String> cmbJabatan;

    public InputKaryawan(main app) {
        Color biruTua  = new Color(18, 38, 76);
        Color biruMuda = new Color(74, 144, 226);
        Color abuLatar = new Color(245, 247, 250);
        Color putihCard = Color.WHITE;

        setBackground(abuLatar);
        setLayout(new BorderLayout());
        setBorder(new EmptyBorder(40, 60, 40, 60));

        // HEADER (judul + tombol logout di kanan atas)
        HeaderBar header = new HeaderBar(app, "FORMULIR PENCATATAN DATA KARYAWAN BARU", "Lengkapi data di bawah untuk menambahkan karyawan");
        add(header, BorderLayout.NORTH);

        // CARD FORM
        JPanel pnlCard = new JPanel(new GridBagLayout());
        pnlCard.setBackground(putihCard);
        pnlCard.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(225, 230, 235), 1),
            new EmptyBorder(35, 40, 35, 40)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 15, 12, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        Font fontLabel = new Font("Segoe UI", Font.BOLD, 13);
        Font fontInput = new Font("Segoe UI", Font.PLAIN, 14);
        javax.swing.border.Border inputBorder = BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 205, 210), 1),
            new EmptyBorder(8, 10, 8, 10)
        );

        // NIK
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0.25;
        JLabel l1 = new JLabel("Nomor Induk Karyawan (NIK)");
        l1.setFont(fontLabel); l1.setForeground(biruTua);
        pnlCard.add(l1, gbc);
        txtNik = new JTextField(); txtNik.setFont(fontInput); txtNik.setBorder(inputBorder);
        gbc.gridx = 1; gbc.weightx = 0.75;
        pnlCard.add(txtNik, gbc);

        // Nama
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0.25;
        JLabel l2 = new JLabel("Nama Lengkap Karyawan");
        l2.setFont(fontLabel); l2.setForeground(biruTua);
        pnlCard.add(l2, gbc);
        txtNama = new JTextField(); txtNama.setFont(fontInput); txtNama.setBorder(inputBorder);
        gbc.gridx = 1; gbc.weightx = 0.75;
        pnlCard.add(txtNama, gbc);

        // Jabatan
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0.25;
        JLabel l3 = new JLabel("Pilih Jabatan");
        l3.setFont(fontLabel); l3.setForeground(biruTua);
        pnlCard.add(l3, gbc);
        String[] listJabatan = {
            " -- SILAHKAN PILIH KODE JABATAN --",
            "1 - Manager",
            "2 - Digital Marketing",
            "3 - Developer",
            "4 - Software Engineer",
            "5 - Designer"
        };
        cmbJabatan = new JComboBox<>(listJabatan);
        cmbJabatan.setFont(fontInput);
        cmbJabatan.setBackground(Color.WHITE);
        gbc.gridx = 1; gbc.weightx = 0.75;
        pnlCard.add(cmbJabatan, gbc);

        // Alamat
        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0.25;
        JLabel l4 = new JLabel("Alamat");
        l4.setFont(fontLabel); l4.setForeground(biruTua);
        pnlCard.add(l4, gbc);
        txtAlamat = new JTextField(); txtAlamat.setFont(fontInput); txtAlamat.setBorder(inputBorder);
        gbc.gridx = 1; gbc.weightx = 0.75;
        pnlCard.add(txtAlamat, gbc);

        // Password Karyawan
        gbc.gridx = 0; gbc.gridy = 4; gbc.weightx = 0.25;
        JLabel l5 = new JLabel("Password Login Karyawan");
        l5.setFont(fontLabel); l5.setForeground(biruTua);
        pnlCard.add(l5, gbc);
        txtPassword = new JPasswordField(); txtPassword.setFont(fontInput); txtPassword.setBorder(inputBorder);
        gbc.gridx = 1; gbc.weightx = 0.75;
        pnlCard.add(txtPassword, gbc);

        JPanel pnlCenterWrapper = new JPanel(new BorderLayout());
        pnlCenterWrapper.setBackground(abuLatar);
        pnlCenterWrapper.setBorder(new EmptyBorder(20, 0, 20, 0));
        pnlCenterWrapper.add(pnlCard, BorderLayout.NORTH);
        add(pnlCenterWrapper, BorderLayout.CENTER);

        // TOMBOL SIMPAN
        JButton btnSimpan = new JButton("SIMPAN DATA KARYAWAN");
        btnSimpan.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btnSimpan.setBackground(biruMuda);
        btnSimpan.setForeground(Color.WHITE);
        btnSimpan.setPreferredSize(new Dimension(0, 50));
        btnSimpan.setFocusPainted(false);
        btnSimpan.setBorder(BorderFactory.createEmptyBorder());
        add(btnSimpan, BorderLayout.SOUTH);

        // AKSI SIMPAN 
        btnSimpan.addActionListener(e -> {
            String nik      = txtNik.getText().trim();
            String nama     = txtNama.getText().trim();
            int selIdx      = cmbJabatan.getSelectedIndex();
            String alamat   = txtAlamat.getText().trim();
            String password = new String(txtPassword.getPassword()).trim();

            // Validasi kosong
            if (nik.isEmpty() || nama.isEmpty() || alamat.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Kolom NIK, Nama, alamat dan Password wajib diisi!",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Validasi NIK hanya angka
            if (!nik.matches("\\d+")) {
                JOptionPane.showMessageDialog(this,
                    "NIK hanya boleh berisi angka!",
                    "Validasi Gagal", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Validasi NIK duplikat
            for (Karyawan existing : DataStore.getDaftarKaryawan()) {
                if (existing.getNik().equals(nik)) {
                    JOptionPane.showMessageDialog(this,
                        "NIK " + nik + " sudah terdaftar! Gunakan NIK yang berbeda.",
                        "NIK Duplikat", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }

            // Validasi jabatan
            if (selIdx == 0) {
                JOptionPane.showMessageDialog(this,
                    "Silakan tentukan Kode Jabatan internal!",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String jabatanFull = (String) cmbJabatan.getSelectedItem();
            String jabatan = jabatanFull.substring(4).trim();

            if (alamat.isEmpty()) alamat = "-";

            // Simpan ke DataStore
            Karyawan k = new Karyawan(nik, nama, jabatan, alamat, password);
            DataStore.tambahKaryawan(k);

            int dialogResult = JOptionPane.showConfirmDialog(
                this,
                "Data karyawan \"" + nama + "\" berhasil disimpan!\nApakah Anda ingin memasukkan data karyawan lagi?",
                "Konfirmasi",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
            );

            if (dialogResult == JOptionPane.YES_OPTION) {
                // Reset form
                txtNik.setText("");
                txtNama.setText("");
                cmbJabatan.setSelectedIndex(0);
                txtAlamat.setText("");
                txtPassword.setText("");
            } else {
                app.getTabelLaporanPanel().refreshTabel();
                app.pindahHalaman("TabelLaporan");
            }
        });
    }
}
