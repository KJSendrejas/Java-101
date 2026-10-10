package dem;

import java.util.*;
import java.awt.*;
import javax.swing.*;
import javax.swing.table.*;

public class App {
	private static ArrayList<Delivery> deliveries = new ArrayList<Delivery>();
	private static JFrame window;
	private static DefaultTableModel tableModel;

	private static JTextField DeliveryIDField;
	private static JTextField CustomerNameField;
	private static JTextField WaterTypeField;
	private static JTextField NumGalField;
	private static JTextField PricePerField;

	private static void refreshTable() {
		tableModel.setRowCount(0);
		for (Delivery delivery : deliveries) {
			Object[] rowData = { delivery.getDeliveryID(), delivery.getCustomerName(), delivery.getWaterType(),
					delivery.getNumGal(), delivery.getPricePer() };
			tableModel.addRow(rowData);
		}
	}

	private static void clearForm() {
		DeliveryIDField.setText("");
		CustomerNameField.setText("");
		WaterTypeField.setText("");
		NumGalField.setText("");
		PricePerField.setText("");

	}

	public static void main(String[] args) {
		FileHandler.creatFile();
		FileHandler.readFile(deliveries);

		JLabel DeliveryIDLabel = new JLabel("DELIVERY ID:");
		DeliveryIDField = new JTextField();
		JLabel CustomerNameLabel = new JLabel("CUSTOMER NAME:");
		CustomerNameField = new JTextField();
		JLabel WaterTypeLabel = new JLabel("WATER TYPE");
		WaterTypeField = new JTextField();
		JLabel NumGalLabel = new JLabel("NUMBER OF GALLONS");
		NumGalField = new JTextField();
		JLabel PricePerLabel = new JLabel("PRICE PER GALLON");
		PricePerField = new JTextField();

		JPanel formPanel = new JPanel();
		formPanel.setLayout(new GridLayout(0, 2));
		formPanel.add(DeliveryIDLabel);
		formPanel.add(DeliveryIDField);
		formPanel.add(CustomerNameLabel);
		formPanel.add(CustomerNameField);
		formPanel.add(WaterTypeLabel);
		formPanel.add(WaterTypeField);
		formPanel.add(NumGalLabel);
		formPanel.add(NumGalField);
		formPanel.add(PricePerLabel);
		formPanel.add(PricePerField);

		String[] columnNames = { "Delivery ID", "Customer Name", "Water Type", "Number of Gallons",
				"Price per Gallons" };
		tableModel = new DefaultTableModel(columnNames, 0);
		JTable table = new JTable(tableModel);
		table.setDefaultEditor(Object.class, null);
		table.setSelectionMode(0);
		JScrollPane tablePanel = new JScrollPane(table);

		table.getSelectionModel().addListSelectionListener(e -> {
			int selectedRow = table.getSelectedRow();
			if (selectedRow != -1) {
				Delivery delivery = deliveries.get(selectedRow);
				String NumGalText = String.valueOf(delivery.getNumGal());
				String PricePerGalText = String.valueOf(delivery.getPricePer());
				DeliveryIDField.setText(delivery.getDeliveryID());
				CustomerNameField.setText(delivery.getCustomerName());
				WaterTypeField.setText(delivery.getWaterType());
				NumGalField.setText(NumGalText);
				PricePerField.setText(PricePerGalText);

			} else {
				clearForm();
			}
		});
		JButton addButton = new JButton("Add");
		JButton updateButton = new JButton("Update");
		JButton deleteButton = new JButton("Delete");
		JPanel buttonsPanel = new JPanel();
		buttonsPanel.add(addButton);
		buttonsPanel.add(updateButton);
		buttonsPanel.add(deleteButton);

		addButton.addActionListener(e -> {
			String DeliveryID = DeliveryIDField.getText().trim();
			String CustomerName = CustomerNameField.getText().trim();
			String WaterType = WaterTypeField.getText().trim();
			String NumGalText = NumGalField.getText().trim();
			String PricePerText = PricePerField.getText().trim();

			if (DeliveryID.isEmpty() || CustomerName.isEmpty() || WaterType.isEmpty() || NumGalText.isEmpty()
					|| PricePerText.isEmpty()) {
				JOptionPane.showMessageDialog(window, "PLS FILL IN ALL FIELDS!!!!");
				return;
			}
			int NumGal;
			try {
				NumGal = Integer.parseInt(NumGalText);
			} catch (Exception ex) {
				JOptionPane.showMessageDialog(window, "NUMBER OF GALLONS MUST A VALID NUMBER!!!!");
				return;
			}
			double PricePer;
			try {
				PricePer = Double.parseDouble(PricePerText);
			} catch (Exception ex) {
				JOptionPane.showMessageDialog(window, "PRICE PER GALLONS MUST A VALID NUMBER!!!!");
				return;
			}
			Delivery delivery = new Delivery(DeliveryID, CustomerName, WaterType, NumGal, PricePer);
			deliveries.add(delivery);
			refreshTable();
			clearForm();
			FileHandler.writeFile(deliveries);
			JOptionPane.showMessageDialog(window, "ADDED!!!");
		});

		updateButton.addActionListener(e -> {
			int selectedRow = table.getSelectedRow();
			if (selectedRow == -1) {
				JOptionPane.showMessageDialog(window, "PLS SELECT A ROW TO UPDATE!!!!");
				return;
			}
			String DeliveryID = DeliveryIDField.getText().trim();
			String CustomerName = CustomerNameField.getText().trim();
			String WaterType = WaterTypeField.getText().trim();
			String NumGalText = NumGalField.getText().trim();
			String PricePerText = PricePerField.getText().trim();

			if (DeliveryID.isEmpty() || CustomerName.isEmpty() || WaterType.isEmpty() || NumGalText.isEmpty()
					|| PricePerText.isEmpty()) {
				JOptionPane.showMessageDialog(window, "PLS FILL IN ALL FIELDS!!!!");
				return;
			}
			int NumGal;
			try {
				NumGal = Integer.parseInt(NumGalText);
			} catch (Exception ex) {
				JOptionPane.showMessageDialog(window, "NUMBER OF GALLONS MUST A VALID NUMBER!!!!");
				return;
			}
			double PricePer;
			try {
				PricePer = Double.parseDouble(PricePerText);
			} catch (Exception ex) {
				JOptionPane.showMessageDialog(window, "PRICE PER GALLONS MUST A VALID NUMBER!!!!");
				return;
			}
			Delivery delivery = new Delivery(DeliveryID, CustomerName, WaterType, NumGal, PricePer);
			deliveries.set(selectedRow, delivery);
			refreshTable();
			clearForm();
			FileHandler.writeFile(deliveries);
			JOptionPane.showMessageDialog(window, "UPDATED SUCCESSFULLY!!!");

		});

		deleteButton.addActionListener(e -> {
			int selectedRow = table.getSelectedRow();
			if (selectedRow == -1) {
				JOptionPane.showMessageDialog(window, "PLS SELECT A ROW TO DELETE!!!!");
				return;
			}
			deliveries.remove(selectedRow);
			refreshTable();
			clearForm();
			FileHandler.writeFile(deliveries);
			JOptionPane.showMessageDialog(window, "DELETED SUCCESSFULLY!!!");

		});

		JPanel content = new JPanel();
		content.setLayout(new BorderLayout());
		content.add(formPanel, BorderLayout.NORTH);
		content.add(tablePanel, BorderLayout.CENTER);
		content.add(buttonsPanel, BorderLayout.SOUTH);

		window = new JFrame("Water Refilling Station Management System");
		window.setContentPane(content);
		window.setDefaultCloseOperation(2);
		window.pack();
		window.setVisible(true);
		window.setLocationRelativeTo(null);

	}

}
