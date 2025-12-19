import javax.swing.*;
import java.awt.*;

public class MainApp extends JFrame {

    private JTextField fieldUsername;
    private JPasswordField fieldPassword;
    public JPanel mainPanel = new JPanel();

    //panel
    void Panel(){
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(300, 400, 200, 400));
    }


    public MainApp() {
        setTitle("Cisco Simulator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(3200, 2000);
        setLocationRelativeTo(null);
        setResizable(true);

        //set panel
        Panel();


        // ===== JUDUL =====
        JLabel judul = new JLabel("Selamat Datang Di Simulasi Cisco");
        judul.setFont(new Font("Arial", Font.BOLD, 100));
        judul.setAlignmentX(Component.CENTER_ALIGNMENT);

        mainPanel.add(judul);
        mainPanel.add(Box.createVerticalStrut(150));

        // ===== USERNAME =====
        JPanel userPanel = new JPanel();
        userPanel.setLayout(new BoxLayout(userPanel, BoxLayout.Y_AXIS));
        userPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel labelUsername = new JLabel("Username");
        labelUsername.setFont(new Font("Arial", Font.BOLD, 50));
        labelUsername.setAlignmentX(Component.CENTER_ALIGNMENT);

        fieldUsername = new JTextField();
        fieldUsername.setMaximumSize(new Dimension(900, 100));
        fieldUsername.setFont(new Font("Arial", Font.PLAIN, 45));

        userPanel.add(labelUsername);
        userPanel.add(Box.createVerticalStrut(30));
        userPanel.add(fieldUsername);

        mainPanel.add(userPanel);
        mainPanel.add(Box.createVerticalStrut(80));

        // ===== PASSWORD =====
        JPanel passPanel = new JPanel();
        passPanel.setLayout(new BoxLayout(passPanel, BoxLayout.Y_AXIS));
        passPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel labelPassword = new JLabel("Password");
        labelPassword.setFont(new Font("Arial", Font.BOLD, 50));
        labelPassword.setAlignmentX(Component.CENTER_ALIGNMENT);

        fieldPassword = new JPasswordField();
        fieldPassword.setMaximumSize(new Dimension(900, 100));
        fieldPassword.setFont(new Font("Arial", Font.PLAIN, 45));

        passPanel.add(labelPassword);
        passPanel.add(Box.createVerticalStrut(30));
        passPanel.add(fieldPassword);

        mainPanel.add(passPanel);
        mainPanel.add(Box.createVerticalStrut(120));

        // ===== TOMBOL LOGIN (ICON ONLY) =====
        ImageIcon iconLogin = new ImageIcon(
                getClass().getResource("/gambar2/login.png")
        );

        Image scaledLogin = iconLogin.getImage().getScaledInstance(500, 180, Image.SCALE_SMOOTH);
        JButton loginBtn = new JButton(new ImageIcon(scaledLogin));

        loginBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginBtn.setBorderPainted(false);
        loginBtn.setFocusPainted(false);
        loginBtn.setContentAreaFilled(false);
        loginBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        loginBtn.addActionListener(e -> loginverif());

        mainPanel.add(loginBtn);
        mainPanel.add(Box.createVerticalStrut(40));

        //-----------------------------------

        ImageIcon iconDaftar = new ImageIcon(
                getClass().getResource("/gambar2/daftar.png")
        );

        Image scaledDaftar = iconDaftar.getImage().getScaledInstance(500, 180, Image.SCALE_SMOOTH);
        JButton daftarButton = new JButton(new ImageIcon(scaledDaftar));

        daftarButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        daftarButton.setBorderPainted(false);
        daftarButton.setFocusPainted(false);
        daftarButton.setContentAreaFilled(false);
        daftarButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        daftarButton.addActionListener(e -> daftar());

        mainPanel.add(daftarButton);

        // ===== PASANG PANEL KE FRAME =====
        add(mainPanel);

        setVisible(true);
    }

    public void loginverif() {
        String nama = fieldUsername.getText().trim();
        String password = new String(fieldPassword.getPassword());

        if(nama.isEmpty() || password.isEmpty()){
            JOptionPane.showMessageDialog(
                    this,
                    "Username atau Password belum terisi",
                    "Info",
                    JOptionPane.INFORMATION_MESSAGE,
                    null
            );
            return;
        }

        mainPanel.removeAll();
        mainPanel.add(new Framework(this));
        mainPanel.revalidate();
        mainPanel.repaint();
    }

    public void daftar() {
        mainPanel.removeAll();
        mainPanel.add(new Framework(this));
        mainPanel.revalidate();
        mainPanel.repaint();
    }

    public void pindah2FrameConnection(String nama){
        mainPanel.removeAll();
        mainPanel.add(new PcConnections(nama, this));
        mainPanel.revalidate();
        mainPanel.repaint();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MainApp::new);
    }
}