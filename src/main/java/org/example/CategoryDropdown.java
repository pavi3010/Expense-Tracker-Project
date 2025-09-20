package org.example;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class CategoryDropdown {
    public static void run() {
        // Create a new JFrame (window)
        JFrame frame = new JFrame("Expense Tracker");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 250);

        // Panel to organize components
        JPanel panel = new JPanel();

        // --- Category Dropdown ---
        JLabel categoryLabel = new JLabel("Select Category:");
        String[] categories = {"Food", "Groceries", "Fuel", "Entertainment", "Clothing"};
        JComboBox<String> categoryDropdown = new JComboBox<>(categories);

        // Variable to store selected category
        final String[] selectedCategory = new String[1];

        // Add ActionListener to capture category selection
        categoryDropdown.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                selectedCategory[0] = (String) categoryDropdown.getSelectedItem();
            }
        });

        // --- Amount Field ---
        JLabel amountLabel = new JLabel("Enter Amount:");
        JTextField amountField = new JTextField(10);

        // Variable to store entered amount
        final double[] enteredAmount = new double[1];

        // --- Date Field ---
        JLabel dateLabel = new JLabel("Enter Date (YYYY-MM-DD):");
        JTextField dateField = new JTextField(10);

        // Variable to store entered date
        final String[] enteredDate = new String[1];

        // --- Button to Capture All Inputs ---
        JButton submitButton = new JButton("Submit");

        // Add ActionListener to handle button click and capture inputs
        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    // Parse and validate the amount entered
                    enteredAmount[0] = Double.parseDouble(amountField.getText());
                    if (enteredAmount[0] < 0) {
                        throw new IllegalArgumentException("Amount cannot be negative.");
                    }

                    // Parse and validate the date entered
                    DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                    LocalDate enteredDateLocal = LocalDate.parse(dateField.getText(), dateFormatter);
                    LocalDate today = LocalDate.now();

                    if (enteredDateLocal.isAfter(today)) {
                        throw new IllegalArgumentException("Date cannot be in the future.");
                    }

                    // If all validations pass, store the date
                    enteredDate[0] = dateField.getText();

                    // Display all captured data in a popup
                    JOptionPane.showMessageDialog(frame,
                            "Category: " + selectedCategory[0] + "\n" +
                            "Amount: " + enteredAmount[0] + "\n" +
                            "Date: " + enteredDate[0],
                            "Input Summary",
                            JOptionPane.INFORMATION_MESSAGE);

                    // Print data to the terminal
                    System.out.println("Entered Date: " + enteredDate[0]);
                    System.out.println("Selected Category: " + selectedCategory[0]);
                    System.out.println("Entered Amount: " + enteredAmount[0]);

                    // Save data to CSV file
                    saveDataToCSV(enteredDate[0], selectedCategory[0], enteredAmount[0]);

                } catch (NumberFormatException ex) {
                    // Show error message for invalid amount format
                    JOptionPane.showMessageDialog(frame,
                            "Please enter a valid number for Amount.",
                            "Input Error",
                            JOptionPane.ERROR_MESSAGE);
                } catch (DateTimeParseException ex) {
                    // Show error message for invalid date format
                    JOptionPane.showMessageDialog(frame,
                            "Please enter a valid date in the format YYYY-MM-DD.",
                            "Input Error",
                            JOptionPane.ERROR_MESSAGE);
                } catch (IllegalArgumentException ex) {
                    // Show error message for negative amount or future date
                    JOptionPane.showMessageDialog(frame,
                            ex.getMessage(),
                            "Input Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Add components to the panel
        panel.add(categoryLabel);
        panel.add(categoryDropdown);
        panel.add(amountLabel);
        panel.add(amountField);
        panel.add(dateLabel);
        panel.add(dateField);
        panel.add(submitButton);

        // Add panel to frame and make it visible
        frame.add(panel);
        frame.setVisible(true);
    }

    // Method to save data to CSV file
    private static void saveDataToCSV(String date, String category, double amount) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("expense_data.csv", true))) {
            // Write data in CSV format with the order date, category, amount
            
            writer.write(date + "," + category + "," + amount);
            writer.newLine();
            writer.flush();
        } catch (IOException e) {
            System.err.println("Error writing to CSV file: " + e.getMessage());
        }
    }
}
