
package lensvault;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;

public class CustomerFrame extends JFrame {

    private JTable customerTable;
    private CustomerDAO customerDAO;
    private JTextField searchField;

    public CustomerFrame() {

        customerDAO = new CustomerDAO();

        setTitle("LensVault - Customer Management");
        setSize(1100, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main Panel
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(new Color(244, 241, 234));
        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(25, 30, 25, 30));

        // Heading
        JLabel heading = new JLabel("Customer Management");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 28));
        heading.setForeground(AppTheme.BACKGROUND);

        JLabel subtitle = new JLabel(
                "Register and manage your customers");
        subtitle.setFont(AppTheme.NORMAL);
        subtitle.setForeground(AppTheme.SECONDARY_TEXT);

        JPanel header = new JPanel(new GridLayout(2, 1, 0, 7));
        header.setBackground(new Color(244, 241, 234));
        header.add(heading);
        header.add(subtitle);

        // Search Field
        searchField = new JTextField(25);
        searchField.setFont(AppTheme.NORMAL);
        searchField.setPreferredSize(new Dimension(250, 36));

        JButton searchButton = createButton("Search");
        JButton clearButton = createButton("Clear");

        searchButton.addActionListener(e -> searchCustomers());

        clearButton.addActionListener(e -> {
            searchField.setText("");
            loadCustomers();
        });

        JPanel searchPanel = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 10, 10));
        searchPanel.setBackground(new Color(244, 241, 234));

        JLabel searchLabel = new JLabel("Search Customer:");
        searchLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        searchLabel.setForeground(AppTheme.BACKGROUND);

        searchPanel.add(searchLabel);
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(clearButton);

        // Top Panel
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(244, 241, 234));
        topPanel.add(header, BorderLayout.NORTH);
        topPanel.add(searchPanel, BorderLayout.SOUTH);

        // Customer Table
        customerTable = new JTable();
        customerTable.setRowHeight(34);
        customerTable.setFont(AppTheme.NORMAL);
        customerTable.setForeground(AppTheme.BACKGROUND);
        customerTable.setBackground(Color.WHITE);
        customerTable.setSelectionBackground(
                new Color(245, 224, 185));
        customerTable.setSelectionForeground(AppTheme.BACKGROUND);
        customerTable.setGridColor(AppTheme.BORDER);
        customerTable.setShowGrid(true);
        customerTable.setFillsViewportHeight(true);
        customerTable.setAutoCreateRowSorter(true);

        JScrollPane scrollPane = new JScrollPane(customerTable);
        scrollPane.setBorder(
                BorderFactory.createLineBorder(AppTheme.BORDER));
        scrollPane.getViewport().setBackground(Color.WHITE);

        // Action Buttons
        JButton addButton = createButton("Add Customer");
        JButton updateButton = createButton("Update Customer");
        JButton deleteButton = createButton("Delete Customer");
        JButton refreshButton = createButton("Refresh Customers");

        addButton.addActionListener(e -> showAddCustomerDialog());
        updateButton.addActionListener(e -> showUpdateCustomerDialog());
        deleteButton.addActionListener(e -> deleteSelectedCustomer());
        refreshButton.addActionListener(e -> loadCustomers());

        JPanel bottomPanel = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 10, 5));
        bottomPanel.setBackground(new Color(244, 241, 234));

        bottomPanel.add(addButton);
        bottomPanel.add(updateButton);
        bottomPanel.add(deleteButton);
        bottomPanel.add(refreshButton);

        // Add Components
        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);

        loadCustomers();

        setVisible(true);
    }

    // Button Styling
    private JButton createButton(String text) {

        JButton button = new JButton(text);
        AppTheme.styleButton(button);

        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return button;
    }

    // Load Customers
    private void loadCustomers() {

        DefaultTableModel model = customerDAO.getAllCustomers();
        customerTable.setModel(model);

        styleTableHeader();
    }

    // Table Header Styling
    private void styleTableHeader() {

        JTableHeader tableHeader = customerTable.getTableHeader();

        tableHeader.setFont(new Font("Segoe UI", Font.BOLD, 14));
        tableHeader.setBackground(AppTheme.SIDEBAR);
        tableHeader.setForeground(AppTheme.GOLD);
        tableHeader.setPreferredSize(new Dimension(0, 38));
    }

    // Search Customers
    private void searchCustomers() {

        String keyword = searchField.getText().trim();

        if (keyword.isEmpty()) {
            loadCustomers();
            return;
        }

        DefaultTableModel model =
                customerDAO.searchCustomers(keyword);

        customerTable.setModel(model);
        styleTableHeader();
    }

    // Add Customer
    private void showAddCustomerDialog() {

        JTextField nameField = new JTextField();
        JTextField phoneField = new JTextField();
        JTextField emailField = new JTextField();

        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));

        panel.setBackground(AppTheme.BACKGROUND);
        panel.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15));

        nameField.setFont(AppTheme.NORMAL);
        phoneField.setFont(AppTheme.NORMAL);
        emailField.setFont(AppTheme.NORMAL);

        nameField.setBackground(Color.WHITE);
        phoneField.setBackground(Color.WHITE);
        emailField.setBackground(Color.WHITE);

        nameField.setForeground(AppTheme.BACKGROUND);
        phoneField.setForeground(AppTheme.BACKGROUND);
        emailField.setForeground(AppTheme.BACKGROUND);

        JLabel nameLabel = new JLabel("Customer Name:");
        JLabel phoneLabel = new JLabel("Phone Number:");
        JLabel emailLabel = new JLabel("Email:");

        for (JLabel label : new JLabel[]{
                nameLabel, phoneLabel, emailLabel}) {

            label.setFont(new Font("Segoe UI", Font.BOLD, 13));
            label.setForeground(AppTheme.GOLD);
        }

        panel.add(nameLabel);
        panel.add(nameField);

        panel.add(phoneLabel);
        panel.add(phoneField);

        panel.add(emailLabel);
        panel.add(emailField);

        int result = JOptionPane.showConfirmDialog(
                this,
                panel,
                "Register New Customer",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (result == JOptionPane.OK_OPTION) {

            String name = nameField.getText().trim();
            String phone = phoneField.getText().trim();
            String email = emailField.getText().trim();

            if (!validateCustomer(name, phone, email)) {
                return;
            }

            boolean added = customerDAO.addCustomer(
                    name, phone, email);

            if (added) {

                JOptionPane.showMessageDialog(
                        this, "Customer registered successfully!");

                loadCustomers();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Unable to register customer. Check Console.");
            }
        }
    }

    // Update Customer
    private void showUpdateCustomerDialog() {

        int selectedRow = customerTable.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(
                    this, "Please select a customer first.");
            return;
        }

        int row = customerTable.convertRowIndexToModel(selectedRow);

        int id = Integer.parseInt(
                customerTable.getModel().getValueAt(row, 0).toString());

        String oldName = customerTable.getModel()
                .getValueAt(row, 1).toString();

        String oldPhone = customerTable.getModel()
                .getValueAt(row, 2).toString();

        Object emailValue = customerTable.getModel()
                .getValueAt(row, 3);

        String oldEmail = emailValue == null ? "" : emailValue.toString();

        JTextField nameField = new JTextField(oldName);
        JTextField phoneField = new JTextField(oldPhone);
        JTextField emailField = new JTextField(oldEmail);

        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));

        panel.setBackground(AppTheme.BACKGROUND);
        panel.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15));

        nameField.setFont(AppTheme.NORMAL);
        phoneField.setFont(AppTheme.NORMAL);
        emailField.setFont(AppTheme.NORMAL);

        nameField.setBackground(Color.WHITE);
        phoneField.setBackground(Color.WHITE);
        emailField.setBackground(Color.WHITE);

        nameField.setForeground(AppTheme.BACKGROUND);
        phoneField.setForeground(AppTheme.BACKGROUND);
        emailField.setForeground(AppTheme.BACKGROUND);

        JLabel nameLabel = new JLabel("Customer Name:");
        JLabel phoneLabel = new JLabel("Phone Number:");
        JLabel emailLabel = new JLabel("Email:");

        JLabel[] labels = {
            nameLabel, phoneLabel, emailLabel
        };

        for (JLabel label : labels) {
            label.setFont(new Font("Segoe UI", Font.BOLD, 13));
            label.setForeground(AppTheme.GOLD);
        }

        panel.add(nameLabel);
        panel.add(nameField);

        panel.add(phoneLabel);
        panel.add(phoneField);

        panel.add(emailLabel);
        panel.add(emailField);

        int result = JOptionPane.showConfirmDialog(
                this,
                panel,
                "Update Customer - ID: " + id,
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (result == JOptionPane.OK_OPTION) {

            String name = nameField.getText().trim();
            String phone = phoneField.getText().trim();
            String email = emailField.getText().trim();

            if (!validateCustomer(name, phone, email)) {
                return;
            }

            boolean updated = customerDAO.updateCustomer(
                    id, name, phone, email);

            if (updated) {

                JOptionPane.showMessageDialog(
                        this, "Customer updated successfully!");

                loadCustomers();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Unable to update customer. Check Console.");
            }
        }
    }

    // Delete Customer
    private void deleteSelectedCustomer() {

        int selectedRow = customerTable.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(
                    this, "Please select a customer first.");
            return;
        }

        int row = customerTable.convertRowIndexToModel(selectedRow);

        int id = Integer.parseInt(
                customerTable.getModel().getValueAt(row, 0).toString());

        String name = customerTable.getModel()
                .getValueAt(row, 1).toString();

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete " + name + "?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (confirm == JOptionPane.YES_OPTION) {

            boolean deleted = customerDAO.deleteCustomer(id);

            if (deleted) {

                JOptionPane.showMessageDialog(
                        this, "Customer deleted successfully!");

                loadCustomers();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Unable to delete customer. Check Console.");
            }
        }
    }

    // Customer Validation
    private boolean validateCustomer(
            String name, String phone, String email) {

        if (name.isEmpty() || phone.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Customer name and phone number are required.");

            return false;
        }

        if (!phone.matches("[0-9]{10}")) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid 10-digit phone number.");

            return false;
        }

        if (!email.isEmpty()
                && !email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid email address.");

            return false;
        }

        return true;
    }
}
