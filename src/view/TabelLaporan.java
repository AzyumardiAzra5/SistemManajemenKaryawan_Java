package view;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.EventObject;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableCellEditor;
import javax.swing.table.TableCellRenderer;
import main.main;
import model.DataStore;
import model.Karyawan;
import model.Perusahaan;

public class TabelLaporan extends JPanel {
    private final main app;
    private final JTable tabel;
    private final DefaultTableModel tableModel;
    private final JLabel lblNamaPerusahaan;
    private final JLabel lblTotal;

    public TabelLaporan(main app) {
        this.app = app;
        Color biruTua  = new Color(18, 38, 76);
        Color biruMuda = new Color(74, 144, 226);
        Color abuLatar = new Color(245, 247, 250);
        Color putih    = Color.WHITE;

        setLayout(new BorderLayout(0, 20));
        setBackground(abuLatar);
        setBorder(new EmptyBorder(40, 60, 40, 60));

        // HEADER (judul + tombol logout di kanan atas)
        HeaderBar header = new HeaderBar(app, "PERUSAHAAN: -", "DASHBOARD REKAPITULASI DATA KARYAWAN");
        this.lblNamaPerusahaan = header.getLabelJudul();
        add(header, BorderLayout.NORTH);

        // TABEL
        String[] kolom = {"NO", "NIK", "NAMA LENGKAP", "JABATAN", "ALAMAT", "AKSI"};
        tableModel = new DefaultTableModel(kolom, 0) {
            @Override public boolean isCellEditable(int r, int c) { return c == 5; }
        };
        tabel = new JTable(tableModel);
        tabel.setFillsViewportHeight(true);
        tabel.setRowHeight(32);
        tabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tabel.setGridColor(new Color(240, 242, 245));
        tabel.setSelectionBackground(new Color(230, 240, 250));

        JTableHeader tableHeader = tabel.getTableHeader();
        tableHeader.setBackground(biruTua);
        tableHeader.setForeground(Color.WHITE);
        tableHeader.setFont(new Font("Segoe UI", Font.BOLD, 13));
        tableHeader.setPreferredSize(new Dimension(0, 40));

        // Lebar kolom
        tabel.getColumnModel().getColumn(0).setMaxWidth(50);   // NO
        tabel.getColumnModel().getColumn(5).setPreferredWidth(160); // AKSI
        tabel.getColumnModel().getColumn(5).setMaxWidth(180);

        // Renderer & Editor tombol Edit/Hapus pada kolom AKSI
        tabel.getColumnModel().getColumn(5).setCellRenderer(new AksiCellRenderer());
        tabel.getColumnModel().getColumn(5).setCellEditor(new AksiCellEditor());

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

        lblTotal = new JLabel("Total Data Karyawan: 0");
        lblTotal.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblTotal.setForeground(biruTua);
        pnlFooter.add(lblTotal, BorderLayout.WEST);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
        btnPanel.setBackground(putih);

        JButton btnTambah = new JButton("Tambah Karyawan");
        btnTambah.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnTambah.setBackground(biruMuda);
        btnTambah.setForeground(Color.WHITE);
        btnTambah.setPreferredSize(new Dimension(190, 35));
        btnTambah.setFocusPainted(false);
        btnTambah.setBorder(BorderFactory.createEmptyBorder());

        btnPanel.add(btnTambah);
        pnlFooter.add(btnPanel, BorderLayout.EAST);
        add(pnlFooter, BorderLayout.SOUTH);

        // AKSI
        btnTambah.addActionListener(e -> app.pindahHalaman("InputKaryawan"));
    }

    public void refreshTabel() {
        String namaP = Perusahaan.getNamaPerusahaan();
        lblNamaPerusahaan.setText("PERUSAHAAN: " + (namaP != null ? namaP.toUpperCase() : "-"));
        tableModel.setRowCount(0);
        int no = 1;
        for (Karyawan k : DataStore.getDaftarKaryawan()) {
            tableModel.addRow(new Object[]{no++, k.getNik(), k.getNama(), k.getJabatan(), k.getAlamat(), k});
        }
        lblTotal.setText("Total Data Karyawan: " + DataStore.getDaftarKaryawan().size());
    }

    // ================= DIALOG EDIT KARYAWAN (Admin CRUD) =================
    private void bukaDialogEdit(Karyawan k) {
        JTextField fNik = new JTextField(k.getNik());
        JTextField fNama = new JTextField(k.getNama());
        String[] listJabatan = {"Manager", "Digital Marketing", "Developer", "Software Engineer", "Designer"};
        JComboBox<String> fJabatan = new JComboBox<>(listJabatan);
        fJabatan.setSelectedItem(k.getJabatan());
        JTextField fAlamat = new JTextField(k.getAlamat());

        JPanel form = new JPanel(new GridLayout(4, 2, 8, 8));
        form.add(new JLabel("NIK:"));         form.add(fNik);
        form.add(new JLabel("Nama:"));        form.add(fNama);
        form.add(new JLabel("Jabatan:"));      form.add(fJabatan);
        form.add(new JLabel("Alamat:"));      form.add(fAlamat);

        int result = JOptionPane.showConfirmDialog(this, form,
            "Edit Data Karyawan", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (result == JOptionPane.OK_OPTION) {
            String nikBaru = fNik.getText().trim();
            String namaBaru = fNama.getText().trim();
            String jabatanBaru = (String) fJabatan.getSelectedItem();
            String alamatBaru = fAlamat.getText().trim();

            if (nikBaru.isEmpty() || namaBaru.isEmpty() || alamatBaru.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Semua kolom wajib diisi!", "Validasi Gagal", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (!nikBaru.matches("\\d+")) {
                JOptionPane.showMessageDialog(this, "NIK hanya boleh berisi angka!", "Validasi Gagal", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (DataStore.nikSudahDipakai(nikBaru, k)) {
                JOptionPane.showMessageDialog(this, "NIK " + nikBaru + " sudah dipakai karyawan lain!", "Validasi Gagal", JOptionPane.ERROR_MESSAGE);
                return;
            }

            DataStore.updateKaryawan(k, nikBaru, namaBaru, jabatanBaru, alamatBaru);
            refreshTabel();
            JOptionPane.showMessageDialog(this, "Data karyawan berhasil diperbarui!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void bukaDialogHapus(Karyawan k) {
        int confirm = JOptionPane.showConfirmDialog(this,
            "Hapus data karyawan \"" + k.getNama() + "\" (NIK: " + k.getNik() + ")?\nTindakan ini tidak dapat dibatalkan.",
            "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (confirm == JOptionPane.YES_OPTION) {
            DataStore.hapusKaryawan(k);
            refreshTabel();
            JOptionPane.showMessageDialog(this, "Data karyawan berhasil dihapus!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    // ================= RENDERER & EDITOR KOLOM AKSI =================
    private class AksiCellRenderer extends JPanel implements TableCellRenderer {
        private final JButton btnEdit = new JButton("Edit");
        private final JButton btnHapus = new JButton("Hapus");

        AksiCellRenderer() {
            setLayout(new FlowLayout(FlowLayout.CENTER, 6, 2));
            stylePanelButtons(btnEdit, btnHapus);
            add(btnEdit);
            add(btnHapus);
        }

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
                                                         boolean hasFocus, int row, int column) {
            return this;
        }
    }

    private class AksiCellEditor extends AbstractCellEditor implements TableCellEditor {
        private Karyawan karyawanBaris;
        private final JPanel panel = new JPanel();
        private final JButton btnEdit = new JButton("Edit");
        private final JButton btnHapus = new JButton("Hapus");

        AksiCellEditor() {
            panel.setLayout(new FlowLayout(FlowLayout.CENTER, 6, 2));
            stylePanelButtons(btnEdit, btnHapus);
            panel.add(btnEdit);
            panel.add(btnHapus);

            btnEdit.addActionListener((ActionEvent e) -> {
                fireEditingStopped();
                if (karyawanBaris != null) bukaDialogEdit(karyawanBaris);
            });
            btnHapus.addActionListener((ActionEvent e) -> {
                fireEditingStopped();
                if (karyawanBaris != null) bukaDialogHapus(karyawanBaris);
            });
        }

        @Override
        public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
            karyawanBaris = (Karyawan) value;
            return panel;
        }

        @Override
        public Object getCellEditorValue() {
            return karyawanBaris;
        }

        @Override
        public boolean isCellEditable(EventObject e) {
            return true;
        }
    }

    private void stylePanelButtons(JButton btnEdit, JButton btnHapus) {
        btnEdit.setFont(new Font("Segoe UI", Font.BOLD, 11));
        btnEdit.setBackground(new Color(74, 144, 226));
        btnEdit.setForeground(Color.WHITE);
        btnEdit.setFocusPainted(false);
        btnEdit.setBorder(BorderFactory.createEmptyBorder(4, 10, 4, 10));
        btnEdit.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        btnHapus.setFont(new Font("Segoe UI", Font.BOLD, 11));
        btnHapus.setBackground(new Color(200, 50, 50));
        btnHapus.setForeground(Color.WHITE);
        btnHapus.setFocusPainted(false);
        btnHapus.setBorder(BorderFactory.createEmptyBorder(4, 10, 4, 10));
        btnHapus.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

}
