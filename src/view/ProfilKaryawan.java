package view;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import main.main;
import model.Karyawan;
import model.Perusahaan;

public class ProfilKaryawan extends JPanel {
    private final main app;
    private final JLabel lblNamaPerusahaan;
    private final DefaultTableModel tableModel;
    private Karyawan karyawanLogin;

    public ProfilKaryawan(main app) {
        this.app = app;

        Color biruTua  = new Color(18, 38, 76);
        Color biruMuda = new Color(74, 144, 226);
        Color abuLatar = new Color(245, 247, 250);
        Color putih    = Color.WHITE;

        setLayout(new BorderLayout(0, 20));
        setBackground(abuLatar);
        setBorder(new EmptyBorder(40, 60, 40, 60));

        // HEADER (judul + tombol logout di kanan atas)
        HeaderBar header = new HeaderBar(app, "PERUSAHAAN: -", "PORTAL DATA PRIBADI KARYAWAN");
        this.lblNamaPerusahaan = header.getLabelJudul();
        add(header, BorderLayout.NORTH);

        // TABEL DATA PRIBADI
        String[] kolom = {"FIELD", "DATA KARYAWAN"};
        tableModel = new DefaultTableModel(kolom, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };

        JTable tabel = new JTable(tableModel);
        tabel.setFillsViewportHeight(true);
        tabel.setRowHeight(38);
        tabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tabel.setGridColor(new Color(240, 242, 245));
        tabel.setSelectionBackground(new Color(230, 240, 250));
        tabel.getColumnModel().getColumn(0).setPreferredWidth(220);
        tabel.getColumnModel().getColumn(0).setMaxWidth(280);

        JTableHeader tableHeader = tabel.getTableHeader();
        tableHeader.setBackground(biruTua);
        tableHeader.setForeground(Color.WHITE);
        tableHeader.setFont(new Font("Segoe UI", Font.BOLD, 13));
        tableHeader.setPreferredSize(new Dimension(0, 40));

        JScrollPane scrollPane = new JScrollPane(tabel);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(220, 225, 230)));
        add(scrollPane, BorderLayout.CENTER);

        // FOOTER
        JPanel pnlFooter = new JPanel(new BorderLayout());
        pnlFooter.setBackground(putih);
        pnlFooter.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(225, 230, 235), 1),
            new EmptyBorder(15, 25, 15, 25)
        ));

        JLabel lblInfo = new JLabel("Anda dapat mengubah Nama dan Alamat, serta mengganti password.");
        lblInfo.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        lblInfo.setForeground(Color.GRAY);
        pnlFooter.add(lblInfo, BorderLayout.WEST);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
        btnPanel.setBackground(putih);

        JButton btnEdit = new JButton("✏  Edit Biodata");
        btnEdit.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnEdit.setBackground(biruMuda);
        btnEdit.setForeground(Color.WHITE);
        btnEdit.setPreferredSize(new Dimension(170, 38));
        btnEdit.setFocusPainted(false);
        btnEdit.setBorder(BorderFactory.createEmptyBorder());

        JButton btnGantiPassword = new JButton("🔒  Ganti Password");
        btnGantiPassword.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnGantiPassword.setBackground(biruTua);
        btnGantiPassword.setForeground(Color.WHITE);
        btnGantiPassword.setPreferredSize(new Dimension(190, 38));
        btnGantiPassword.setFocusPainted(false);
        btnGantiPassword.setBorder(BorderFactory.createEmptyBorder());

        btnPanel.add(btnEdit);
        btnPanel.add(btnGantiPassword);
        pnlFooter.add(btnPanel, BorderLayout.EAST);
        add(pnlFooter, BorderLayout.SOUTH);

        // AKSI EDIT BIODATA (Nama & Alamat)
        btnEdit.addActionListener(e -> {
            if (karyawanLogin == null) return;

            JTextField fNama = new JTextField(karyawanLogin.getNama());
            JTextField fAlamat = new JTextField(karyawanLogin.getAlamat());

            JPanel form = new JPanel(new GridLayout(2, 2, 8, 8));
            form.add(new JLabel("Nama Lengkap:")); form.add(fNama);
            form.add(new JLabel("Alamat:"));        form.add(fAlamat);

            int result = JOptionPane.showConfirmDialog(this, form,
                "Edit Biodata", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

            if (result == JOptionPane.OK_OPTION) {
                String namaBaru = fNama.getText().trim();
                String alamatBaru = fAlamat.getText().trim();

                if (namaBaru.isEmpty() || alamatBaru.isEmpty()) {
                    JOptionPane.showMessageDialog(this,
                        "Nama dan Alamat wajib diisi!",
                        "Validasi Gagal", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                karyawanLogin.setNama(namaBaru);
                karyawanLogin.setAlamat(alamatBaru);
                loadData(karyawanLogin);
                JOptionPane.showMessageDialog(this,
                    "Biodata berhasil diperbarui!",
                    "Sukses", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        // AKSI GANTI PASSWORD (wajib verifikasi password lama)
        btnGantiPassword.addActionListener(e -> {
            if (karyawanLogin == null) return;

            JPasswordField fPassLama = new JPasswordField();
            JPasswordField fPassBaru = new JPasswordField();
            JPasswordField fPassKonfirmasi = new JPasswordField();

            JPanel form = new JPanel(new GridLayout(3, 2, 8, 8));
            form.add(new JLabel("Password Lama:"));        form.add(fPassLama);
            form.add(new JLabel("Password Baru:"));        form.add(fPassBaru);
            form.add(new JLabel("Konfirmasi Password Baru:")); form.add(fPassKonfirmasi);

            int result = JOptionPane.showConfirmDialog(this, form,
                "Ganti Password", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

            if (result == JOptionPane.OK_OPTION) {
                String passLama = new String(fPassLama.getPassword()).trim();
                String passBaru = new String(fPassBaru.getPassword()).trim();
                String passKonfirmasi = new String(fPassKonfirmasi.getPassword()).trim();

                if (passLama.isEmpty() || passBaru.isEmpty() || passKonfirmasi.isEmpty()) {
                    JOptionPane.showMessageDialog(this,
                        "Semua kolom password wajib diisi!",
                        "Validasi Gagal", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (!passLama.equals(karyawanLogin.getPassword())) {
                    JOptionPane.showMessageDialog(this,
                        "Password lama yang Anda masukkan salah!",
                        "Verifikasi Gagal", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (!passBaru.equals(passKonfirmasi)) {
                    JOptionPane.showMessageDialog(this,
                        "Password baru dan konfirmasi tidak sama!",
                        "Validasi Gagal", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (passBaru.equals(passLama)) {
                    JOptionPane.showMessageDialog(this,
                        "Password baru tidak boleh sama dengan password lama!",
                        "Validasi Gagal", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                karyawanLogin.setPassword(passBaru);
                JOptionPane.showMessageDialog(this,
                    "Password berhasil diubah! Gunakan password baru saat login berikutnya.",
                    "Sukses", JOptionPane.INFORMATION_MESSAGE);
            }
        });
    }

    public void loadData(Karyawan k) {
        this.karyawanLogin = k;
        lblNamaPerusahaan.setText("PERUSAHAAN: " +
            (Perusahaan.getNamaPerusahaan() != null
                ? Perusahaan.getNamaPerusahaan().toUpperCase()
                : "-"));
        tableModel.setRowCount(0);
        tableModel.addRow(new Object[]{"Nomor Induk Karyawan (NIK)", k.getNik()});
        tableModel.addRow(new Object[]{"Nama Lengkap",               k.getNama()});
        tableModel.addRow(new Object[]{"Jabatan",                    k.getJabatan()});
        tableModel.addRow(new Object[]{"Alamat",                     k.getAlamat()});
    }
}
