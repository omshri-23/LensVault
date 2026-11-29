
package lensvault;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;

public class EquipmentFrame extends JFrame {

	private JTable equipmentTable;
	private EquipmentDAO equipmentDAO;
	private JTextField searchField;

	public EquipmentFrame() {

		equipmentDAO = new EquipmentDAO();

		setTitle("LensVault - Equipment Management");
		setSize(1100, 650);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setLocationRelativeTo(null);

		// Main Panel
		JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
		mainPanel.setBackground(new Color(244, 241, 234));
		mainPanel.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

		// Heading
		JLabel heading = new JLabel("Equipment Inventory");
		heading.setFont(new Font("Segoe UI", Font.BOLD, 28));
		heading.setForeground(AppTheme.BACKGROUND);

		JLabel subtitle = new JLabel("Manage your photography equipment");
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

		searchButton.addActionListener(e -> searchEquipment());

		clearButton.addActionListener(e -> {
			searchField.setText("");
			loadEquipment();
		});

		JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
		searchPanel.setBackground(new Color(244, 241, 234));

		JLabel searchLabel = new JLabel("Search Equipment:");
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

		// Equipment Table
		equipmentTable = new JTable();
		equipmentTable.setRowHeight(34);
		equipmentTable.setFont(AppTheme.NORMAL);
		equipmentTable.setForeground(AppTheme.BACKGROUND);
		equipmentTable.setBackground(Color.WHITE);
		equipmentTable.setSelectionBackground(new Color(245, 224, 185));
		equipmentTable.setSelectionForeground(AppTheme.BACKGROUND);
		equipmentTable.setGridColor(AppTheme.BORDER);
		equipmentTable.setShowGrid(true);
		equipmentTable.setFillsViewportHeight(true);

		JTableHeader tableHeader = equipmentTable.getTableHeader();
		tableHeader.setFont(new Font("Segoe UI", Font.BOLD, 14));
		tableHeader.setBackground(AppTheme.SIDEBAR);
		tableHeader.setForeground(AppTheme.GOLD);
		tableHeader.setPreferredSize(new Dimension(0, 38));

		JScrollPane scrollPane = new JScrollPane(equipmentTable);
		scrollPane.setBorder(BorderFactory.createLineBorder(AppTheme.BORDER));
		scrollPane.getViewport().setBackground(Color.WHITE);

		// Action Buttons
		JButton addButton = createButton("Add Equipment");
		JButton updateButton = createButton("Update Equipment");
		JButton deleteButton = createButton("Delete Equipment");
		JButton refreshButton = createButton("Refresh Inventory");

		addButton.addActionListener(e -> showAddEquipmentDialog());
		updateButton.addActionListener(e -> showUpdateEquipmentDialog());
		deleteButton.addActionListener(e -> deleteSelectedEquipment());
		refreshButton.addActionListener(e -> loadEquipment());

		JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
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

		loadEquipment();

		setVisible(true);
	}

	// Button Styling
	private JButton createButton(String text) {

		JButton button = new JButton(text);
		AppTheme.styleButton(button);

		button.setCursor(new Cursor(Cursor.HAND_CURSOR));

		return button;
	}

	// Load Equipment
	private void loadEquipment() {

		DefaultTableModel model = equipmentDAO.getAllEquipment();
		equipmentTable.setModel(model);

		JTableHeader tableHeader = equipmentTable.getTableHeader();
		tableHeader.setFont(new Font("Segoe UI", Font.BOLD, 14));
		tableHeader.setBackground(AppTheme.SIDEBAR);
		tableHeader.setForeground(AppTheme.GOLD);
	}

	// Search Equipment
	private void searchEquipment() {

		String keyword = searchField.getText().trim();

		if (keyword.isEmpty()) {
			loadEquipment();
			return;
		}

		DefaultTableModel model = equipmentDAO.searchEquipment(keyword);

		equipmentTable.setModel(model);
	}

	// Add Equipment
	private void showAddEquipmentDialog() {

		JTextField nameField = new JTextField();
		JTextField categoryField = new JTextField();
		JTextField priceField = new JTextField();

		String[] statuses = { "AVAILABLE", "RENTED", "MAINTENANCE" };

		JComboBox<String> statusBox = new JComboBox<>(statuses);

		JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));

		panel.setBackground(AppTheme.BACKGROUND);
		panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

		nameField.setFont(AppTheme.NORMAL);
		categoryField.setFont(AppTheme.NORMAL);
		priceField.setFont(AppTheme.NORMAL);

		statusBox.setFont(AppTheme.NORMAL);

		nameField.setBackground(Color.WHITE);
		categoryField.setBackground(Color.WHITE);
		priceField.setBackground(Color.WHITE);

		nameField.setForeground(AppTheme.BACKGROUND);
		categoryField.setForeground(AppTheme.BACKGROUND);
		priceField.setForeground(AppTheme.BACKGROUND);

		panel.setBackground(AppTheme.BACKGROUND);

		JLabel nameLabel = new JLabel("Equipment Name:");
		JLabel categoryLabel = new JLabel("Category:");
		JLabel priceLabel = new JLabel("Price Per Day:");
		JLabel statusLabel = new JLabel("Status:");

		JLabel[] labels = { nameLabel, categoryLabel, priceLabel, statusLabel };

		for (JLabel label : labels) {
			label.setFont(new Font("Segoe UI", Font.BOLD, 13));
			label.setForeground(AppTheme.GOLD);
		}

		panel.add(nameLabel);
		panel.add(nameField);

		panel.add(categoryLabel);
		panel.add(categoryField);

		panel.add(priceLabel);
		panel.add(priceField);

		panel.add(statusLabel);
		panel.add(statusBox);

		int result = JOptionPane.showConfirmDialog(this, panel, "Add New Equipment", JOptionPane.OK_CANCEL_OPTION,
				JOptionPane.PLAIN_MESSAGE);

		if (result == JOptionPane.OK_OPTION) {

			String name = nameField.getText().trim();
			String category = categoryField.getText().trim();
			String status = (String) statusBox.getSelectedItem();

			if (name.isEmpty() || category.isEmpty() || priceField.getText().trim().isEmpty()) {

				JOptionPane.showMessageDialog(this, "Please fill in all fields.");
				return;
			}

			try {

				double price = Double.parseDouble(priceField.getText().trim());

				if (price <= 0) {
					JOptionPane.showMessageDialog(this, "Price must be greater than zero.");
					return;
				}

				boolean added = equipmentDAO.addEquipment(name, category, price, status);

				if (added) {
					JOptionPane.showMessageDialog(this, "Equipment added successfully!");
					loadEquipment();
				} else {
					JOptionPane.showMessageDialog(this, "Unable to add equipment. Check Console.");
				}

			} catch (NumberFormatException e) {
				JOptionPane.showMessageDialog(this, "Please enter a valid numeric price.");
			}
		}
	}

	// Update Equipment
	private void showUpdateEquipmentDialog() {

		int selectedRow = equipmentTable.getSelectedRow();

		if (selectedRow == -1) {
			JOptionPane.showMessageDialog(this, "Please select an equipment record first.");
			return;
		}

		int row = equipmentTable.convertRowIndexToModel(selectedRow);

		int id = Integer.parseInt(equipmentTable.getModel().getValueAt(row, 0).toString());

		String oldName = equipmentTable.getModel().getValueAt(row, 1).toString();

		String oldCategory = equipmentTable.getModel().getValueAt(row, 2).toString();

		String oldPrice = equipmentTable.getModel().getValueAt(row, 3).toString();

		String oldStatus = equipmentTable.getModel().getValueAt(row, 4).toString();

		JTextField nameField = new JTextField(oldName);
		JTextField categoryField = new JTextField(oldCategory);
		JTextField priceField = new JTextField(oldPrice);

		String[] statuses = { "AVAILABLE", "RENTED", "MAINTENANCE" };

		JComboBox<String> statusBox = new JComboBox<>(statuses);

		statusBox.setSelectedItem(oldStatus);

		JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));

		panel.setBackground(AppTheme.BACKGROUND);
		panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

		nameField.setFont(AppTheme.NORMAL);
		categoryField.setFont(AppTheme.NORMAL);
		priceField.setFont(AppTheme.NORMAL);
		statusBox.setFont(AppTheme.NORMAL);

		nameField.setBackground(Color.WHITE);
		categoryField.setBackground(Color.WHITE);
		priceField.setBackground(Color.WHITE);

		nameField.setForeground(AppTheme.BACKGROUND);
		categoryField.setForeground(AppTheme.BACKGROUND);
		priceField.setForeground(AppTheme.BACKGROUND);

		JLabel nameLabel = new JLabel("Equipment Name:");
		JLabel categoryLabel = new JLabel("Category:");
		JLabel priceLabel = new JLabel("Price Per Day:");
		JLabel statusLabel = new JLabel("Status:");

		JLabel[] labels = { nameLabel, categoryLabel, priceLabel, statusLabel };

		for (JLabel label : labels) {
			label.setFont(new Font("Segoe UI", Font.BOLD, 13));
			label.setForeground(AppTheme.GOLD);
		}

		panel.add(nameLabel);
		panel.add(nameField);

		panel.add(categoryLabel);
		panel.add(categoryField);

		panel.add(priceLabel);
		panel.add(priceField);

		panel.add(statusLabel);
		panel.add(statusBox);

		int result = JOptionPane.showConfirmDialog(this, panel, "Update Equipment - ID: " + id,
				JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

		if (result == JOptionPane.OK_OPTION) {

			String name = nameField.getText().trim();
			String category = categoryField.getText().trim();
			String status = (String) statusBox.getSelectedItem();

			if (name.isEmpty() || category.isEmpty() || priceField.getText().trim().isEmpty()) {

				JOptionPane.showMessageDialog(this, "Please fill in all fields.");
				return;
			}

			try {

				double price = Double.parseDouble(priceField.getText().trim());

				if (price <= 0) {
					JOptionPane.showMessageDialog(this, "Price must be greater than zero.");
					return;
				}

				boolean updated = equipmentDAO.updateEquipment(id, name, category, price, status);

				if (updated) {
					JOptionPane.showMessageDialog(this, "Equipment updated successfully!");
					loadEquipment();
				} else {
					JOptionPane.showMessageDialog(this, "Unable to update equipment. Check Console.");
				}

			} catch (NumberFormatException e) {
				JOptionPane.showMessageDialog(this, "Please enter a valid numeric price.");
			}
		}
	}

	// Delete Equipment
	private void deleteSelectedEquipment() {

		int selectedRow = equipmentTable.getSelectedRow();

		if (selectedRow == -1) {
			JOptionPane.showMessageDialog(this, "Please select an equipment record first.");
			return;
		}

		int row = equipmentTable.convertRowIndexToModel(selectedRow);

		int id = Integer.parseInt(equipmentTable.getModel().getValueAt(row, 0).toString());

		String name = equipmentTable.getModel().getValueAt(row, 1).toString();

		int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete " + name + "?",
				"Confirm Delete", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

		if (confirm == JOptionPane.YES_OPTION) {

			boolean deleted = equipmentDAO.deleteEquipment(id);

			if (deleted) {
				JOptionPane.showMessageDialog(this, "Equipment deleted successfully!");
				loadEquipment();
			} else {
				JOptionPane.showMessageDialog(this, "Unable to delete equipment. Check Console.");
			}
		}
	}
}
