package view;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import main.main;
import model.Admin;
import model.DataStore;
import model.Karyawan;

public class Login extends JPanel {

    public Login(main app) {
        Color biruTua  = new Color(18, 38, 76);
        Color biruMuda = new Color(74, 144, 226);
        Color abuLatar = new Color(245, 247, 250);
        Color putihCard = Color.WHITE;

        setBackground(abuLatar);
        setLayout(new GridBagLayout());

        // CARD UTAMA 
        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(putihCard);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 225, 230), 1),
            new EmptyBorder(40, 50, 45, 50)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.insets = new Insets(8, 0, 8, 0);

        // Judul
        JLabel lblTitle = new JLabel("SISTEM MANAJEMEN KARYAWAN", JLabel.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitle.setForeground(biruTua);
        gbc.gridy = 0;
        card.add(lblTitle, gbc);

        JLabel lblSub = new JLabel("Silakan login untuk melanjutkan", JLabel.CENTER);
        lblSub.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblSub.setForeground(Color.GRAY);
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 30, 0);
        card.add(lblSub, gbc);

        // ROLE SELECTOR 
        gbc.insets = new Insets(6, 0, 6, 0);
        JLabel lblRole = new JLabel("Login Sebagai", JLabel.CENTER);
        lblRole.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblRole.setForeground(biruTua);
        gbc.gridy = 2;
        card.add(lblRole, gbc);

        JPanel rolePanel = new JPanel(new GridLayout(1, 2, 12, 0));
        rolePanel.setBackground(putihCard);

        JToggleButton btnRoleAdmin    = new JToggleButton("Admin");
        JToggleButton btnRoleKaryawan = new JToggleButton("Karyawan");
        ButtonGroup roleGroup = new ButtonGroup();
        roleGroup.add(btnRoleAdmin);
        roleGroup.add(btnRoleKaryawan);

        styleRoleBtn(btnRoleAdmin,    biruTua, biruMuda, putihCard);
        styleRoleBtn(btnRoleKaryawan, biruTua, biruMuda, putihCard);
        btnRoleAdmin.setSelected(true);
        btnRoleAdmin.setBackground(biruTua);
        btnRoleAdmin.setForeground(Color.WHITE);

        rolePanel.add(btnRoleAdmin);
        rolePanel.add(btnRoleKaryawan);
        gbc.gridy = 3;
        gbc.insets = new Insets(6, 0, 20, 0);
        card.add(rolePanel, gbc);

        // LABEL USERNAME
        gbc.insets = new Insets(6, 0, 4, 0);
        JLabel lblUser = new JLabel("Username", JLabel.LEFT);
        lblUser.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblUser.setForeground(biruTua);
        gbc.gridy = 4;
        card.add(lblUser, gbc);

        JTextField txtUser = new JTextField(22);
        txtUser.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtUser.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(biruMuda, 1),
            new EmptyBorder(10, 12, 10, 12)
        ));
        gbc.gridy = 5;
        card.add(txtUser, gbc);

        // PASSWORD 
        gbc.insets = new Insets(14, 0, 4, 0);
        JLabel lblPass = new JLabel("Password", JLabel.LEFT);
        lblPass.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblPass.setForeground(biruTua);
        gbc.gridy = 6;
        card.add(lblPass, gbc);

        JPasswordField txtPass = new JPasswordField(22);
        txtPass.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtPass.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(biruMuda, 1),
            new EmptyBorder(10, 12, 10, 12)
        ));
        gbc.gridy = 7;
        gbc.insets = new Insets(6, 0, 28, 0);
        card.add(txtPass, gbc);

        // TOMBOL LOGIN 
        JButton btnLogin = new JButton("MASUK");
        btnLogin.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnLogin.setBackground(biruTua);
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setPreferredSize(new Dimension(0, 46));
        btnLogin.setFocusPainted(false);
        btnLogin.setBorder(BorderFactory.createEmptyBorder());
        gbc.gridy = 8;
        gbc.insets = new Insets(0, 0, 0, 0);
        card.add(btnLogin, gbc);

        add(card);

        // EVENT: role toggle ubah label
        btnRoleAdmin.addActionListener(e -> {
            btnRoleAdmin.setBackground(biruTua);
            btnRoleAdmin.setForeground(Color.WHITE);
            btnRoleKaryawan.setBackground(new Color(240, 243, 248));
            btnRoleKaryawan.setForeground(biruTua);
            lblUser.setText("Username");
            txtUser.setToolTipText("Masukkan username admin");
        });

        btnRoleKaryawan.addActionListener(e -> {
            btnRoleKaryawan.setBackground(biruTua);
            btnRoleKaryawan.setForeground(Color.WHITE);
            btnRoleAdmin.setBackground(new Color(240, 243, 248));
            btnRoleAdmin.setForeground(biruTua);
            lblUser.setText("Nomor Induk Karyawan (NIK)");
            txtUser.setToolTipText("Masukkan NIK karyawan");
        });

        // EVENT: LOGIN
        btnLogin.addActionListener(e -> {
            String userInput = txtUser.getText().trim();
            String passInput = new String(txtPass.getPassword()).trim();

            if (userInput.isEmpty() || passInput.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Username / NIK dan Password wajib diisi!",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (btnRoleAdmin.isSelected()) {
                // Login Admin
                Admin admin = DataStore.loginAdmin(userInput, passInput);
                if (admin != null) {
                    app.getTabelLaporanPanel().refreshTabel();
                    app.pindahHalaman("TabelLaporan");
                } else {
                    JOptionPane.showMessageDialog(this,
                        "Username atau Password admin salah!",
                        "Login Gagal", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                // Login Karyawan
                Karyawan karyawan = DataStore.loginKaryawan(userInput, passInput);
                if (karyawan != null) {
                    app.setKaryawanLogin(karyawan);
                    app.getProfilKaryawanPanel().loadData(karyawan);
                    app.pindahHalaman("ProfilKaryawan");
                } else {
                    JOptionPane.showMessageDialog(this,
                        "NIK tidak terdaftar atau Password salah!\nPastikan NIK sudah diinput oleh Admin.",
                        "Login Gagal", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }

    private void styleRoleBtn(JToggleButton btn, Color biruTua, Color biruMuda, Color putihCard) {
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setBackground(new Color(240, 243, 248));
        btn.setForeground(biruTua);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 210, 225), 1),
            new EmptyBorder(10, 0, 10, 0)
        ));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }
}
