import javax.swing.*;
import java.awt.*;

public class Framework extends JPanel {

    private MainApp mainApp;

    public Framework(MainApp mainApp){
        this.mainApp = mainApp;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));

        //JUDUL
        JLabel judul = new JLabel("Framework Cisco");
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

        JPanel panelTools = setUp_panelTool();

        add(panelTools, BorderLayout.SOUTH);
    }

    // Panel Tool Buat Add Component dibawah ini ⬇️

    public void setupPanelButton(JButton temp){
        temp.setFont(new Font("Arial", Font.BOLD, 30));
        temp.setPreferredSize(new Dimension(250, 100));
        temp.setBorderPainted(true);
        temp.setFocusPainted(false);
        temp.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    JPanel setUp_panelTool() {
        JPanel panelTools = new JPanel();
        panelTools.setLayout(new BoxLayout(panelTools, BoxLayout.X_AXIS));
        panelTools.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panelTools.setBackground(new Color(240, 240, 240));
        panelTools.setPreferredSize(new Dimension(0, 140));

        // Button Add Admin PC
        JButton addAdminPc = new JButton("Add Admin PC");
        setupPanelButton(addAdminPc);
        addAdminPc.addActionListener(e -> mainApp.pindah2FrameConnection("Admin PC"));

        // Button Add Switch
        JButton btnAddSwitch = new JButton("Add Switch");
        setupPanelButton(btnAddSwitch);
        btnAddSwitch.addActionListener(e -> mainApp.pindah2FrameConnection("Switch"));

        // Button Add Router
        JButton btnAddRouter = new JButton("Add Router");
        setupPanelButton(btnAddRouter);
        btnAddRouter.addActionListener(e -> mainApp.pindah2FrameConnection("Router"));

        // Button Add Host PC
        JButton addPC = new JButton("Add Host PC");
        setupPanelButton(addPC);
        addPC.addActionListener(e -> mainApp.pindah2FrameConnection("Host PC"));

        JButton Save = new JButton("Save Progress");
        setupPanelButton(Save);

        JButton Logout = new JButton("Logout");
        setupPanelButton(Logout);
        Logout.addActionListener(e -> {
            mainApp.mainPanel.removeAll();
            mainApp.mainPanel.add(new Framework(mainApp));
            mainApp.mainPanel.revalidate();
            mainApp.mainPanel.repaint();
        });

        panelTools.add(addAdminPc);
        panelTools.add(Box.createHorizontalStrut(20));
        panelTools.add(btnAddSwitch);
        panelTools.add(Box.createHorizontalStrut(20));
        panelTools.add(btnAddRouter);
        panelTools.add(Box.createHorizontalStrut(20));
        panelTools.add(addPC);
        panelTools.add(Box.createHorizontalStrut(20));
        panelTools.add(Save);
        panelTools.add(Box.createHorizontalStrut(20));
        panelTools.add(Logout);
        panelTools.add(Box.createHorizontalGlue());

        return panelTools;
    }
}