import javax.swing.*;
import java.awt.*;

public class PcConnections extends JPanel {

    private MainApp mainApp;

    public PcConnections(String nama, MainApp mainApp){
        this.mainApp = mainApp;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));

        //JUDUL
        JLabel judul = new JLabel(nama + " Connection");
        judul.setFont(new Font("Arial", Font.BOLD, 100));
        judul.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(30, 20, 30, 20));
        headerPanel.add(judul);

        add(headerPanel, BorderLayout.NORTH);

        // FRAME POLOS (CANVAS AREA)
        JPanel framePolos = new JPanel();
        framePolos.setBackground(Color.WHITE);
        framePolos.setBorder(BorderFactory.createLineBorder(Color.BLACK, 4));
        framePolos.setLayout(new FlowLayout(FlowLayout.LEFT, 20, 20));

        add(framePolos, BorderLayout.CENTER);

        // PANEL TOOL BAWAH
        JPanel panelTools = new JPanel();
        panelTools.setLayout(new BoxLayout(panelTools, BoxLayout.X_AXIS));
        panelTools.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panelTools.setBackground(new Color(240, 240, 240));
        panelTools.setPreferredSize(new Dimension(0, 140));

        JButton btnBack = new JButton("Back");
        btnBack.setFont(new Font("Arial", Font.BOLD, 30));
        btnBack.setPreferredSize(new Dimension(250, 100));
        btnBack.setBorderPainted(true);
        btnBack.setFocusPainted(false);
        btnBack.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnBack.addActionListener(e -> mainApp.mainPanel.removeAll());
        btnBack.addActionListener(e -> {
            mainApp.mainPanel.add(new Framework(mainApp));
            mainApp.mainPanel.revalidate();
            mainApp.mainPanel.repaint();
        });

        JButton btnSave = new JButton("Save");
        btnSave.setFont(new Font("Arial", Font.BOLD, 30));
        btnSave.setPreferredSize(new Dimension(250, 100));
        btnSave.setBorderPainted(true);
        btnSave.setFocusPainted(false);
        btnSave.setCursor(new Cursor(Cursor.HAND_CURSOR));

        panelTools.add(btnBack);
        panelTools.add(Box.createHorizontalStrut(20));
        panelTools.add(btnSave);
        panelTools.add(Box.createHorizontalGlue());

        add(panelTools, BorderLayout.SOUTH);
    }
}