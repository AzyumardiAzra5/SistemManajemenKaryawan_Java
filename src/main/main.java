package main;

import java.awt.CardLayout;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import model.Karyawan;
import view.InputKaryawan;
import view.Login;
import view.ProfilKaryawan;
import view.TabelLaporan;

public class main extends JFrame {
    private final CardLayout cardLayout = new CardLayout();
    private final JPanel mainPanel = new JPanel(cardLayout);

    private TabelLaporan panelLaporan;
    private ProfilKaryawan panelProfilKaryawan;
    private Karyawan karyawanLogin;

    public main() {
        initWindow();
        initComponents();
    }

    private void initWindow() {
        setTitle("Sistem Manajemen Data Karyawan");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setSize(1280, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        add(mainPanel);
    }

    private void initComponents() {
        panelLaporan        = new TabelLaporan(this);
        panelProfilKaryawan = new ProfilKaryawan(this);

        mainPanel.add(new Login(this),            "Login");
        mainPanel.add(new InputKaryawan(this),    "InputKaryawan");
        mainPanel.add(panelLaporan,               "TabelLaporan");
        mainPanel.add(panelProfilKaryawan,        "ProfilKaryawan");

        // Halaman Login
        cardLayout.show(mainPanel, "Login");
    }

    // Navigasi
    public void pindahHalaman(String namaHalaman) {
        cardLayout.show(mainPanel, namaHalaman);
    }

    // Getter panel
    public TabelLaporan getTabelLaporanPanel()        { return panelLaporan; }
    public ProfilKaryawan getProfilKaryawanPanel()    { return panelProfilKaryawan; }

    // Karyawan login
    public void setKaryawanLogin(Karyawan k)          { this.karyawanLogin = k; }
    public Karyawan getKaryawanLogin()                { return karyawanLogin; }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new main().setVisible(true));
    }
}
