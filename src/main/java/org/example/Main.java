package org.example;

import javax.swing.*;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        IncomeRepository incomeRepository = new IncomeRepositoryimpl();
        IncomeService incomeService = new IncomeService(incomeRepository);
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Expense Tracking System ===");
            System.out.println("0. Add expense");
            System.out.println("1. Add Income");
            System.out.println("2. Update Income");
            System.out.println("3. Delete Income");
            System.out.println("4. View All Incomes");
            System.out.println("5. Filtering the expenses");
            System.out.println("6. View expenses visually");
            System.out.println("7. View Income visually");
            System.out.println("8. Exit");




            int choice = 0;
            while (true) {
                try {
                    System.out.print("Choose an option: ");
                    choice = scanner.nextInt();
                    break;
                } catch (Exception e) {
                    System.out.println("Invalid choice! Please try again.");
                    scanner.nextLine();  // Consume newline
                }
            }

            scanner.nextLine();  // Consume newline

            switch (choice) {
                case 0:
                    CategoryDropdown.run();
                    break;
                case 1:
                    addIncome(incomeService, scanner);
                    break;
                case 2:

                    updateIncome(incomeService, scanner);
                    break;
                case 3:
                    deleteIncome(incomeService, scanner);
                    break;
                case 4:
                    viewIncome(incomeService);
                    break;
                case 5:
                    Filter.Filters.run(scanner);
                    break;
                case 6:
                    SwingUtilities.invokeLater(() -> {
                        ExpenseVisualizer visualizer = new ExpenseVisualizer("src/main/java/org/example/expenses.csv");
                        visualizer.setVisible(true);
                        visualizer.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                    });
                    break;
                case 7:
                    SwingUtilities.invokeLater(() -> {
                        IncomeTracker tracker = new IncomeTracker("src/main/java/org/example/incomes.csv");
                        tracker.setVisible(true);
                        tracker.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                    });
                    break;
                case 8:
                    System.out.println("Exiting...");
                    scanner.close();
                    System.exit(0);
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }

    // Method to add income
    private static void addIncome(IncomeService incomeService, Scanner scanner) {
        /*System.out.print("Enter User ID: ");
        int userId = scanner.nextInt();
        scanner.nextLine(); // Consume newline

         */

        System.out.print("Enter Source of Income: ");
        String source = scanner.nextLine();

        System.out.print("Enter Amount: ");
        double amount = scanner.nextDouble();

        System.out.print("Enter Date (YYYY-MM-DD): ");
        String dateStr = scanner.next();
        LocalDate date = LocalDate.parse(dateStr);

        Income income = new Income(0, source, amount, date);
        incomeService.addIncome(income);
        System.out.println("Income added successfully!");
    }

    // Method to update income
    private static void updateIncome(IncomeService incomeService, Scanner scanner) {

        incomeService.display_allIncomes();
        System.out.print("Enter Income ID to update: ");
        int incomeId = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        Income income = incomeService.getIncomeById(incomeId);
        if (income != null) {
            System.out.println("Current Income: " + income);

            System.out.print("Enter new Amount: ");
            double amount = scanner.nextDouble();

            income.setAmount(amount);
            incomeService.editIncome(income);
            System.out.println("Income updated successfully!");
        } else {
            System.out.println("Income ID not found!");
        }
    }

    // Method to delete income
    private static void deleteIncome(IncomeService incomeService, Scanner scanner) {
        incomeService.display_allIncomes();
        System.out.print("Enter Income ID to delete: ");
        int incomeId = scanner.nextInt();

        Income income = incomeService.getIncomeById(incomeId);
        if (income != null) {
            incomeService.deleteIncome(incomeId);
            System.out.println("Income deleted successfully!");
        } else {
            System.out.println("Income ID not found!");
        }
    }
/*
    // Method to view incomes by user ID
    private static void viewIncomesByUserId(IncomeService incomeService, Scanner scanner) {
        System.out.print("Enter User ID: ");
        int userId = scanner.nextInt();

        List<Income> incomes = incomeService.getIncomesByUser(userId);
        if (!incomes.isEmpty()) {
            System.out.println("Incomes for User ID " + userId + ":");
            for (Income income : incomes) {
                System.out.println(income);
            }
        } else {
            System.out.println("No incomes found for User ID " + userId);
        }
    }


 */


    // Method to view income by income ID
    private static void viewIncome(IncomeService incomeService) {
        incomeService.display_allIncomes();
    }
}

