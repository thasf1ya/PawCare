
package com.pawcare.ui;

import com.pawcare.util.Theme;
import com.pawcare.util.IconUtil;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class MainFrame extends JFrame {

    private final JPanel content =
            new JPanel(new BorderLayout());

    private JButton activeButton;

    public MainFrame() {

        setTitle("PawCare - Pet Clinic Management");
        setSize(1250, 850);
        setMinimumSize(new Dimension(1050, 700));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        setJMenuBar(createMenu());

        add(createSidebar(), BorderLayout.WEST);
        add(content, BorderLayout.CENTER);

        showDashboard();
    }

    // Top menu
    private JMenuBar createMenu() {

        JMenuBar menuBar = new JMenuBar();

        JMenu home = new JMenu("Home");
        JMenu records = new JMenu("Records");
        JMenu help = new JMenu("Help");

        JMenuItem dashboard = new JMenuItem("Dashboard");

        dashboard.addActionListener(e -> showDashboard());

        JMenuItem exit = new JMenuItem("Exit");

        exit.addActionListener(e -> dispose());

        JMenuItem pets = new JMenuItem("Manage Pets");

        pets.addActionListener(e -> showPets());

        JMenuItem vets =
                new JMenuItem("Manage Veterinarians");

        vets.addActionListener(e -> showVets());

        JMenuItem appointments =
                new JMenuItem("Manage Appointments");

        appointments.addActionListener(
                e -> showAppointments());

        JMenuItem about = new JMenuItem("About PawCare");

        about.addActionListener(e ->
                JOptionPane.showMessageDialog(this,

                        "PawCare 2.0\n"
                                + "Happy paws, healthy lives.\n\n"
                                + "Pet Clinic Management System\n"
                                + "Java Swing & Object Serialization"));

        home.add(dashboard);
        home.addSeparator();
        home.add(exit);

        records.add(pets);
        records.add(vets);
        records.add(appointments);

        help.add(about);

        menuBar.add(home);
        menuBar.add(records);
        menuBar.add(help);

        return menuBar;
    }

    // Sidebar
    private JPanel createSidebar() {

        JPanel sidebar = new JPanel();

        sidebar.setBackground(Theme.FOREST);

        sidebar.setPreferredSize(new Dimension(225, 0));

        sidebar.setLayout(
                new BoxLayout(sidebar, BoxLayout.Y_AXIS));

        sidebar.setBorder(
                new EmptyBorder(30, 16, 20, 16));

        JLabel logo = new JLabel("PawCare");

        logo.setIcon(
                IconUtil.create("paw", Theme.WHITE, 28));

        logo.setIconTextGap(8);

        logo.setFont(
                new Font("Georgia", Font.BOLD, 28));

        logo.setForeground(Theme.WHITE);

        JLabel subtitle =
                new JLabel("Happy paws, healthy lives.");

        subtitle.setFont(
                new Font("Segoe UI", Font.PLAIN, 11));

        subtitle.setForeground(Theme.SOFT_SAGE);

        sidebar.add(logo);
        sidebar.add(Box.createVerticalStrut(8));
        sidebar.add(subtitle);
        sidebar.add(Box.createVerticalStrut(40));

        JLabel section = new JLabel("WORKSPACE");

        section.setFont(
                new Font("Segoe UI", Font.BOLD, 11));

        section.setForeground(Theme.SOFT_SAGE);

        sidebar.add(section);
        sidebar.add(Box.createVerticalStrut(15));

        sidebar.add(navButton(
                "Overview", "home", this::showDashboard));

        sidebar.add(Box.createVerticalStrut(8));

        sidebar.add(navButton(
                "Pets", "paw", this::showPets));

        sidebar.add(Box.createVerticalStrut(8));

        sidebar.add(navButton(
                "Veterinarians", "vet", this::showVets));

        sidebar.add(Box.createVerticalStrut(8));

        sidebar.add(navButton(
                "Appointments", "calendar",
                this::showAppointments));

        sidebar.add(Box.createVerticalGlue());

        JLabel footer = new JLabel("PawCare 2.0");

        footer.setForeground(Theme.SOFT_SAGE);

        sidebar.add(footer);

        return sidebar;
    }

    // Sidebar navigation button
    private JButton navButton(
            String text, String icon, Runnable action) {

        JButton button = Theme.button(text);

        button.setName(text);

        button.setIcon(
                IconUtil.create(icon, Theme.WHITE, 20));

        button.setIconTextGap(12);

        button.setAlignmentX(Component.LEFT_ALIGNMENT);

        button.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 46));

        button.setHorizontalAlignment(
                SwingConstants.LEFT);

        button.setBorder(
                new EmptyBorder(12, 12, 12, 12));

        button.addActionListener(e -> action.run());

        if (text.equals("Overview")) {
            activeButton = button;
        }

        return button;
    }

    // Highlight active page
    private void highlight(String page) {

        for (Component component :
                getContentPane().getComponents()) {

            if (component instanceof JPanel panel
                    && component != content) {

                for (Component child : panel.getComponents()) {

                    if (child instanceof JButton button) {

                        button.setBackground(Theme.FOREST);

                        if (page.equals(button.getName())) {

                            button.setBackground(
                                    new Color(82, 121, 96));

                            activeButton = button;
                        }
                    }
                }
            }
        }
    }

    // Change page
    private void setPage(JPanel panel) {

        content.removeAll();

        content.add(panel, BorderLayout.CENTER);

        content.revalidate();
        content.repaint();
    }

    private void showDashboard() {

        highlight("Overview");

        setPage(new DashboardPanel(
                this::showPets,
                this::showVets,
                this::showAppointments
        ));
    }

    private void showPets() {

        highlight("Pets");

        setPage(new PetPanel());
    }

    private void showVets() {

        highlight("Veterinarians");

        setPage(new VeterinarianPanel());
    }

    private void showAppointments() {

        highlight("Appointments");

        setPage(new AppointmentPanel());
    }
}
