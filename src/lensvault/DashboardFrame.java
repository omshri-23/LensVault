
package lensvault;

import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame {

    public DashboardFrame() {

        setTitle("LensVault - Camera Rental Management");
        setSize(1200, 750);
        setMinimumSize(new Dimension(1000, 650));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main Layout
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(244, 241, 234));

        // Sidebar
        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(230, 680));
        sidebar.setBackground(AppTheme.SIDEBAR);
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(
                BorderFactory.createEmptyBorder(25, 15, 20, 15));

        // Logo
        JLabel logo = new JLabel("  LENSVAULT");
        logo.setFont(new Font("Segoe UI", Font.BOLD, 23));
        logo.setForeground(AppTheme.GOLD);
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel logoSubtitle = new JLabel("  CAMERA MANAGEMENT");
        logoSubtitle.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        logoSubtitle.setForeground(AppTheme.SECONDARY_TEXT);
        logoSubtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        sidebar.add(logo);
        sidebar.add(Box.createVerticalStrut(5));
        sidebar.add(logoSubtitle);

        sidebar.add(Box.createVerticalStrut(55));

        JLabel menuLabel = new JLabel("  MAIN MENU");
        menuLabel.setForeground(AppTheme.SECONDARY_TEXT);
        menuLabel.setFont(new Font("Segoe UI", Font.BOLD, 11));
        menuLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        sidebar.add(menuLabel);
        sidebar.add(Box.createVerticalStrut(15));

        // Navigation Buttons
        JButton dashboardButton = createSidebarButton("Dashboard");
        JButton equipmentButton = createSidebarButton("Equipment");
        JButton customerButton = createSidebarButton("Customers");

        sidebar.add(dashboardButton);
        sidebar.add(Box.createVerticalStrut(10));

        sidebar.add(equipmentButton);
        sidebar.add(Box.createVerticalStrut(10));

        sidebar.add(customerButton);

        equipmentButton.addActionListener(e -> {
            new EquipmentFrame();
        });

        customerButton.addActionListener(e -> {
            new CustomerFrame();
        });

        sidebar.add(Box.createVerticalGlue());

        JLabel footer = new JLabel("LensVault Mini Project");
        footer.setForeground(AppTheme.SECONDARY_TEXT);
        footer.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        footer.setAlignmentX(Component.LEFT_ALIGNMENT);

        sidebar.add(footer);

        // Content Area
        JPanel content = new JPanel(new BorderLayout(20, 20));
        content.setBackground(new Color(244, 241, 234));
        content.setBorder(
                BorderFactory.createEmptyBorder(30, 35, 30, 35));

        // Top Header
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(244, 241, 234));

        JLabel welcome = new JLabel("Welcome to LensVault");
        welcome.setFont(new Font("Segoe UI", Font.BOLD, 28));
        welcome.setForeground(AppTheme.BACKGROUND);

        JLabel description = new JLabel(
                "Manage your photography equipment and customers.");

        description.setFont(AppTheme.NORMAL);
        description.setForeground(new Color(110, 110, 110));

        JPanel titlePanel = new JPanel(new GridLayout(2, 1, 0, 8));
        titlePanel.setBackground(new Color(244, 241, 234));

        titlePanel.add(welcome);
        titlePanel.add(description);

        topPanel.add(titlePanel, BorderLayout.WEST);

        content.add(topPanel, BorderLayout.NORTH);

        // Welcome Banner
        JPanel banner = new JPanel(new BorderLayout(15, 10));
        banner.setBackground(AppTheme.BACKGROUND);
        banner.setBorder(
                BorderFactory.createEmptyBorder(25, 25, 25, 25));

        JPanel bannerText = new JPanel(new GridLayout(3, 1, 0, 8));
        bannerText.setBackground(AppTheme.BACKGROUND);

        JLabel bannerTitle = new JLabel("Capture. Manage. Create.");
        bannerTitle.setForeground(AppTheme.GOLD);
        bannerTitle.setFont(new Font("Segoe UI", Font.BOLD, 25));

        JLabel bannerDescription = new JLabel(
                "Your photography equipment management workspace.");

        bannerDescription.setForeground(AppTheme.TEXT);
        bannerDescription.setFont(AppTheme.NORMAL);

        JLabel bannerNote = new JLabel(
                "Simple management for your photography business.");

        bannerNote.setForeground(AppTheme.SECONDARY_TEXT);
        bannerNote.setFont(new Font("Segoe UI", Font.PLAIN, 12));

        bannerText.add(bannerTitle);
        bannerText.add(bannerDescription);
        bannerText.add(bannerNote);

        JLabel cameraIcon = new JLabel("CAMERA");
        cameraIcon.setForeground(AppTheme.GOLD);
        cameraIcon.setFont(new Font("Segoe UI", Font.BOLD, 20));

        banner.add(bannerText, BorderLayout.CENTER);
        banner.add(cameraIcon, BorderLayout.EAST);

        // Module Cards
        JPanel cardsPanel = new JPanel(new GridLayout(1, 2, 20, 20));
        cardsPanel.setBackground(new Color(244, 241, 234));

        JPanel equipmentCard = createCard(
                "EQUIPMENT",
                "Manage cameras, lenses and accessories.",
                "Open Equipment"
        );

        JPanel customerCard = createCard(
                "CUSTOMERS",
                "Register and view customer information.",
                "Open Customers"
        );

        JButton openEquipment = (JButton)
                equipmentCard.getClientProperty("actionButton");

        JButton openCustomers = (JButton)
                customerCard.getClientProperty("actionButton");

        openEquipment.addActionListener(e -> new EquipmentFrame());
        openCustomers.addActionListener(e -> new CustomerFrame());

        cardsPanel.add(equipmentCard);
        cardsPanel.add(customerCard);

        // Center Layout
        JPanel centerPanel = new JPanel(new BorderLayout(20, 25));
        centerPanel.setBackground(new Color(244, 241, 234));

        centerPanel.add(banner, BorderLayout.NORTH);
        centerPanel.add(cardsPanel, BorderLayout.CENTER);

        content.add(centerPanel, BorderLayout.CENTER);

     // Dashboard Statistics

     EquipmentDAO equipmentDAO = new EquipmentDAO();
     CustomerDAO customerDAO = new CustomerDAO();

     JPanel statisticsPanel = new JPanel(
             new GridLayout(1, 3, 15, 15));

     statisticsPanel.setBackground(
             new Color(244, 241, 234));

     JPanel totalCard = createStatisticCard(
             "TOTAL EQUIPMENT",
             String.valueOf(equipmentDAO.getTotalEquipment()));

     JPanel availableCard = createStatisticCard(
             "AVAILABLE EQUIPMENT",
             String.valueOf(equipmentDAO.getAvailableEquipment()));

     JPanel customerStatsCard = createStatisticCard(
    	        "TOTAL CUSTOMERS",
    	        String.valueOf(customerDAO.getTotalCustomers()));

     statisticsPanel.add(totalCard);
     statisticsPanel.add(availableCard);
     statisticsPanel.add(customerStatsCard);

     centerPanel.add(statisticsPanel, BorderLayout.SOUTH);


        // Footer
        JLabel bottomText = new JLabel(
                "LENSVAULT  |  Camera & Equipment Rental Management System");

        bottomText.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        bottomText.setForeground(new Color(120, 120, 120));

        content.add(bottomText, BorderLayout.SOUTH);

        // Add Main Components
        mainPanel.add(sidebar, BorderLayout.WEST);
        mainPanel.add(content, BorderLayout.CENTER);

        add(mainPanel);

        setVisible(true);
    }

    // Sidebar Button
    private JButton createSidebarButton(String text) {

        JButton button = new JButton(text);

        button.setMaximumSize(new Dimension(200, 45));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);

        button.setBackground(AppTheme.SIDEBAR);
        button.setForeground(AppTheme.TEXT);

        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setHorizontalAlignment(SwingConstants.LEFT);

        button.setCursor(
                new Cursor(Cursor.HAND_CURSOR));

        return button;
    }

    // Dashboard Card
    private JPanel createCard(String title,
                              String description,
                              String buttonText) {

        JPanel card = new JPanel(new BorderLayout(10, 15));

        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(AppTheme.BORDER),
                BorderFactory.createEmptyBorder(25, 20, 25, 20)
        ));

        JLabel heading = new JLabel(title);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 19));
        heading.setForeground(AppTheme.BACKGROUND);

        JLabel detail = new JLabel(
                "<html>" + description + "</html>");

        detail.setFont(AppTheme.NORMAL);
        detail.setForeground(new Color(110, 110, 110));

        JButton actionButton = new JButton(buttonText);
        AppTheme.styleButton(actionButton);

        JPanel textPanel = new JPanel(new GridLayout(2, 1, 0, 12));
        textPanel.setBackground(Color.WHITE);

        textPanel.add(heading);
        textPanel.add(detail);

        card.add(textPanel, BorderLayout.CENTER);
        card.add(actionButton, BorderLayout.SOUTH);

        card.putClientProperty("actionButton", actionButton);

        return card;
    }

private JPanel createStatisticCard(String title, String value) {

    JPanel card = new JPanel(new GridLayout(2, 1, 5, 10));

    card.setBackground(Color.WHITE);

    card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(AppTheme.BORDER),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
    ));

    JLabel heading = new JLabel(title);
    heading.setFont(new Font("Segoe UI", Font.BOLD, 12));
    heading.setForeground(new Color(110, 110, 110));

    JLabel number = new JLabel(value);
    number.setFont(new Font("Segoe UI", Font.BOLD, 28));
    number.setForeground(AppTheme.GOLD);

    card.add(heading);
    card.add(number);

    return card;
}

}
