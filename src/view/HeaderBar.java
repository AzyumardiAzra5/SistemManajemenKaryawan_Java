package view;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import main.main;

public class HeaderBar extends JPanel {

    private final JLabel lblJudul;

    public HeaderBar(main app, String judul, String subJudul) {
        Color biruTua = new Color(18, 38, 76);

        setLayout(new BorderLayout());
        setBackground(biruTua);
        setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(12, 26, 53), 1),
            new EmptyBorder(18, 25, 18, 18)
        ));

        // Bagian kiri: judul + subjudul
        JPanel pnlTeks = new JPanel(new GridLayout(2, 1, 0, 6));
        pnlTeks.setOpaque(false);

        JLabel lblJudul = this.lblJudul = new JLabel(judul, JLabel.LEFT);
        lblJudul.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblJudul.setForeground(Color.WHITE);

        JLabel lblSub = new JLabel(subJudul, JLabel.LEFT);
        lblSub.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblSub.setForeground(new Color(200, 210, 230));

        pnlTeks.add(lblJudul);
        pnlTeks.add(lblSub);
        add(pnlTeks, BorderLayout.WEST);

        // Bagian kanan atas: tombol Logout
        JButton btnLogout = new JButton("Logout");
        btnLogout.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnLogout.setBackground(new Color(200, 50, 50));
        btnLogout.setForeground(Color.WHITE);
        btnLogout.setPreferredSize(new Dimension(100, 34));
        btnLogout.setFocusPainted(false);
        btnLogout.setBorder(BorderFactory.createEmptyBorder());
        btnLogout.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        JPanel pnlLogoutWrapper = new JPanel(new GridBagLayout());
        pnlLogoutWrapper.setOpaque(false);
        pnlLogoutWrapper.add(btnLogout);
        add(pnlLogoutWrapper, BorderLayout.EAST);

        btnLogout.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this,
                "Apakah Anda yakin ingin logout?",
                "Konfirmasi Logout", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                app.setKaryawanLogin(null);
                app.pindahHalaman("Login");
            }
        });
    }

    public JLabel getLabelJudul() {
        return lblJudul;
    }
}
