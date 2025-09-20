package org.example;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
//import java.util.Scanner;


class Filter {
    String filepath;

    Filter() {
        this.filepath = "expense_data.csv";
    }

    Filter(String newpath) {
        this.filepath = newpath;
    }

    void noFilter() {
        try (BufferedReader reader = new BufferedReader(new FileReader(filepath))) {
            //String line = reader.readLine();
            System.out.printf("%-15s %-10s%n", "Date", "Category", "Amount");
            System.out.println("---------------------------------------------");
            String line;
            while ((line = reader.readLine()) != null) {
                String[] values = line.split(",");
                /*System.out.println("Date: " + values[0] + "\tCategory: " +
                    (values[1].equals("null") ? "N/A" : values[1]) + "\t\tAmount: " + values[2]);*/
                    System.out.printf("%-15s %-15s %-10s%n", values[0],
                    values[1].equals("null") ? "N/A" : values[1], values[2]);
            }
        } catch (IOException | NumberFormatException e) {
            e.printStackTrace();
        }
    }

    Map<String,Double> filterByAmount(double threshold) {
        Map<String, Double> map = new HashMap<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filepath))) {
            //String line = reader.readLine();
            System.out.printf("%-15s %-15s %-10s%n", "Date", "Category", "Amount");
            System.out.println("---------------------------------------------");
            String line;
            while ((line = reader.readLine()) != null) {
                String[] values = line.split(",");
                double amount = Double.parseDouble(values[2]);

                if (amount > threshold) {
                    /*System.out.println("Date: " + values[0] + "\tCategory: " +
                        (values[1].equals("null") ? "N/A" : values[1]) + "\t\tAmount: " + values[2]);*/
                        System.out.printf("%-15s %-15s %-10s%n", values[0],
                    values[1].equals("null") ? "N/A" : values[1], values[2]);

                        String key = values[0];
                        Double value = values[2].equals("null") ? null : Double.parseDouble(values[2]);
                        map.put(key, value);

                }
            }
        } catch (IOException | NumberFormatException e) {
            e.printStackTrace();
        }
        return map;

    }

    Map<String,Double> filterByCategory(String category) {
        Map<String, Double> map = new HashMap<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filepath))) {
            //System.out.println("Category: Fuel");
            //String line = reader.readLine();
            System.out.printf("%-15s %-15s %-10s%n", "Date", "Category", "Amount");
            System.out.println("---------------------------------------------");
            String line;
            while ((line = reader.readLine()) != null) {
                //System.out.println(line);
                String[] values = line.split(",");
                if (values.length < 3) continue;
                
                String current_category = values[1].trim();

                if (category.equals(current_category)) {
                    /*System.out.println("Date: " + values[0] + "\tCategory: " +
                        (values[1].equals("null") ? "N/A" : values[1]) + "\t\tAmount: " + values[2]);*/
                        System.out.printf("%-15s %-15s %-10s%n", values[0],
                    values[1].equals("null") ? "N/A" : values[1], values[2]);

                    String key = values[0];
                    Double value = values[2].equals("null") ? null : Double.parseDouble(values[2]);
                    map.put(key, value);
                }
            }
        } catch (IOException | NumberFormatException e) {
            e.printStackTrace();
        }
        return map;
    }


    Map<String,Double> filterByDate(String fromDateStr, String toDateStr) {
        Map<String, Double> map = new HashMap<>();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate fromDate = null;
        LocalDate toDate = null;

        try {
            fromDate = fromDateStr != null ? LocalDate.parse(fromDateStr, formatter) : LocalDate.MIN;
            toDate = toDateStr != null ? LocalDate.parse(toDateStr, formatter) : LocalDate.now();

            try (BufferedReader reader = new BufferedReader(new FileReader(filepath))) {
                String line;
                System.out.printf("%-15s %-15s %-10s%n", "Date", "Category", "Amount");
                System.out.println("---------------------------------------------");
                while ((line = reader.readLine()) != null) {
                    String[] values = line.split(",");
                    LocalDate recordDate = LocalDate.parse(values[0], formatter);

                    if ((recordDate.isEqual(fromDate) || recordDate.isAfter(fromDate)) &&
                        (recordDate.isEqual(toDate) || recordDate.isBefore(toDate))) {

                        /*System.out.println("Date: " + values[0] + "\tCategory: " +
                            (values[1].equals("null") ? "N/A" : values[1]) + "\t\tAmount: " + values[2]);*/
                            System.out.printf("%-15s %-15s %-10s%n", values[0],
                    values[1].equals("null") ? "N/A" : values[1], values[2]);
                        String key = values[0];
                        Double value = values[2].equals("null") ? null : Double.parseDouble(values[2]);
                        map.put(key, value);
                    }
                }
            } catch (IOException | NumberFormatException e) {
                e.printStackTrace();
            }
        } catch (DateTimeParseException e) {
            System.err.println("Error parsing date. Please ensure the date format is yyyy-MM-dd.");
        }
        return map;
    }

    /*void applyCombinedFilters(double amountThreshold, String category, String fromDateStr, String toDateStr) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate fromDate = fromDateStr != null ? LocalDate.parse(fromDateStr, formatter) : LocalDate.MIN;
        LocalDate toDate = toDateStr != null ? LocalDate.parse(toDateStr, formatter) : LocalDate.now();

        try (BufferedReader reader = new BufferedReader(new FileReader(filepath))) {
            String line;

            
            System.out.printf("%-15s %-15s %-10s%n", "Date", "Category", "Amount");
            System.out.println("---------------------------------------------");

            while ((line = reader.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length < 3) continue;

                LocalDate recordDate;
                try {
                    recordDate = LocalDate.parse(values[0].trim(), formatter);
                } catch (DateTimeParseException e) {
                    System.err.println("Skipping record with invalid date: " + values[0]);
                    continue;
                }

                double amount;
                try {
                    amount = Double.parseDouble(values[2].trim());
                } catch (NumberFormatException e) {
                    System.err.println("Skipping record with invalid amount: " + values[2]);
                    continue;
                }

                String recordCategory = values[1].trim();

                boolean matchesAmount = (amountThreshold == null) || (amount > amountThreshold);
                //boolean matchesAmount = amount > amountThreshold;
                boolean matchesCategory = category == null || category.equalsIgnoreCase(recordCategory);
                boolean matchesDate = (recordDate.isEqual(fromDate) || recordDate.isAfter(fromDate)) &&
                                      (recordDate.isEqual(toDate) || recordDate.isBefore(toDate));

                
                if (matchesAmount && matchesCategory && matchesDate) {
                    System.out.printf("%-15s %-15s %-10s%n", values[0], 
                                      recordCategory.equals("null") ? "N/A" : recordCategory, values[2]);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }*/

    Map<String,Double> applyCombinedFilters(double amountThreshold, String category, String fromDateStr, String toDateStr) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate fromDate = fromDateStr != null ? LocalDate.parse(fromDateStr, formatter) : LocalDate.MIN;
        LocalDate toDate = toDateStr != null ? LocalDate.parse(toDateStr, formatter) : LocalDate.now();
        Map<String, Double> map = new HashMap<>();
    
        try (BufferedReader reader = new BufferedReader(new FileReader(filepath))) {
            String line;
    
            // Print table headers
            System.out.printf("%-15s %-15s %-10s%n", "Date", "Category", "Amount");
            System.out.println("---------------------------------------------");
    
            while ((line = reader.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length < 3) continue;
    
                LocalDate recordDate;
                try {
                    recordDate = LocalDate.parse(values[0].trim(), formatter);
                } catch (DateTimeParseException e) {
                    System.err.println("Skipping record with invalid date: " + values[0]);
                    continue;
                }
    
                double amount;
                try {
                    amount = Double.parseDouble(values[2].trim());
                } catch (NumberFormatException e) {
                    System.err.println("Skipping record with invalid amount: " + values[2]);
                    continue;
                }
    
                String recordCategory = values[1].trim();
    
                // Apply all filters: amount, category, and date range
                boolean matchesAmount = (amount > amountThreshold);
                boolean matchesCategory = (category == null) || category.equalsIgnoreCase(recordCategory);
                boolean matchesDate = (recordDate.isEqual(fromDate) || recordDate.isAfter(fromDate)) &&
                                      (recordDate.isEqual(toDate) || recordDate.isBefore(toDate));
    
                // Print record if it matches all conditions
                if (matchesAmount && matchesCategory && matchesDate) {
                    System.out.printf("%-15s %-15s %-10s%n", values[0],
                                      recordCategory.equals("null") ? "N/A" : recordCategory, values[2]);
                    String key = values[0];
                    Double value = values[2].equals("null") ? null : Double.parseDouble(values[2]);
                    map.put(key, value);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return map;
}


public class Filters {
    public static void run(Scanner sc) {
        // Create a Filter object with the default file path
        Filter filter = new Filter();

        //System.out.println("\nDisplaying all records:\n");
        //filter.noFilter();
/*
        double amountThreshold;
        System.out.println("\n Enter the threshold amount: ");
        amountThreshold = sc.nextInt();
        sc.nextLine();
        String category;
        System.out.println("\n Enter the category: ");
        category = sc.nextLine();
        String fromDate;
        System.out.println("\n Enter the from date(yyyy-mm-dd): ");
        fromDate = sc.nextLine();
        String toDate;
        System.out.println("\n Enter the to date(yyyy-mm-dd): ");
        toDate = sc.nextLine();


        System.out.println("\nDisplaying records with amount greater than " + amountThreshold+"\n");
        filter.filterByAmount(amountThreshold);

        System.out.println("\nDisplaying records in Category: " + category+"\n");
        filter.filterByCategory(category);

        System.out.println("\nDisplaying records by Date From: "+fromDate+"  To: "+toDate+"\n");
        filter.filterByDate(fromDate,toDate);

        //System.out.println("\nDisplaying records by Date From: "+fromDate+"  To: "+toDate+"\n");
        //filter.applyCombinedFilters(amountThreshold, category, fromDate, toDate);


        */

        System.out.println("1.Filter by amount");
        System.out.println("2.Filter by category");
        System.out.println("3.Filter by date");
        System.out.println("4.Filter by all");

        int choice = sc.nextInt();
        sc.nextLine();
         switch (choice){
             case 1:
                System.out.println("Enter the amount threshold: ");
                double amountThreshold = sc.nextDouble();
                sc.nextLine();
                Map<String,Double> m1 = filter.filterByAmount(amountThreshold);
                ExpenseVisualizer expenseVisualizer = new ExpenseVisualizer(m1);
                expenseVisualizer.setVisible(true);
                expenseVisualizer.setDefaultCloseOperation(javax.swing.JFrame.DISPOSE_ON_CLOSE);
                break;
            case 2:
                System.out.println("Enter the category: ");
                String category = sc.nextLine();
                Map<String,Double> m2= filter.filterByCategory(category);
                ExpenseVisualizer expenseVisualizer1 = new ExpenseVisualizer(m2);
                expenseVisualizer1.setVisible(true);
                expenseVisualizer1.setDefaultCloseOperation(javax.swing.JFrame.DISPOSE_ON_CLOSE);
                break;
            case 3:
                System.out.println("Enter the from date (yyyy-MM-dd): ");
                String fromDate = sc.nextLine();
                System.out.println("Enter the to date (yyyy-MM-dd): ");
                String toDate = sc.nextLine();
                //filter.filterByDate(fromDate, toDate);
                Map<String,Double> m3 = filter.filterByDate(fromDate, toDate);
                ExpenseVisualizer expenseVisualizer2 = new ExpenseVisualizer(m3);
                expenseVisualizer2.setVisible(true);
                expenseVisualizer2.setDefaultCloseOperation(javax.swing.JFrame.DISPOSE_ON_CLOSE);
                break;
            case 4:
                System.out.println("Enter the amount threshold: ");
                double amountThreshold1 = sc.nextDouble();
                sc.nextLine();
                System.out.println("Enter the category: ");
                String category1 = sc.nextLine();
                System.out.println("Enter the from date (yyyy-MM-dd): ");
                String fromDate1 = sc.nextLine();
                System.out.println("Enter the to date (yyyy-MM-dd): ");
                String toDate1 = sc.nextLine();
                //filter.applyCombinedFilters(amountThreshold1, category1, fromDate1, toDate1);
                Map<String,Double> m4 = filter.applyCombinedFilters(amountThreshold1, category1, fromDate1, toDate1);
                ExpenseVisualizer expenseVisualizer3 = new ExpenseVisualizer(m4);
                expenseVisualizer3.setVisible(true);
                expenseVisualizer3.setDefaultCloseOperation(javax.swing.JFrame.DISPOSE_ON_CLOSE);
                break;
            default:
                System.out.println("Invalid choice! Please try again.");
                break;

         }
    }





}
}
