package org.example;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PiePlot;
import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.data.general.DefaultPieDataset;

import javax.swing.*;
import java.awt.*;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class ExpenseVisualizer extends JFrame {

    public ExpenseVisualizer(String filePath) {
        // Load and process data
        Map<String, Double> expenseData = loadExpenseData(filePath);
        visual_thing(expenseData);
    }
    public ExpenseVisualizer(Map<String, Double> expenseData){
        visual_thing(expenseData);
    }

    private void visual_thing(Map<String, Double> expenseData) {
        setTitle("Expense Visualizer");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        // Create charts
        JPanel pieChartPanel = createPieChart(expenseData);
        JPanel barChartPanel = createBarChart(expenseData);

        // Set up layout
        setLayout(new GridLayout(1, 2));
        add(pieChartPanel);
        add(barChartPanel);
    }






    // Method to load and aggregate expenses from CSV
    private Map<String, Double> loadExpenseData(String filePath) {
        Map<String, Double> expenseData = new HashMap<>();

        try (CSVReader reader = new CSVReader(new FileReader(filePath))) {
            reader.skip(1); // Skip header line

            expenseData = reader.readAll().stream()
                    .collect(Collectors.groupingBy(
                            row -> row[1], // Group by Category
                            Collectors.summingDouble(row -> Double.parseDouble(row[2])) // Sum Amount
                    ));
        } catch (IOException e) {
            e.printStackTrace();
        } catch (CsvException e) {
            throw new RuntimeException(e);
        }
        return expenseData;
    }

    // Method to create Pie Chart
    private JPanel createPieChart(Map<String, Double> expenseData) {
        DefaultPieDataset pieDataset = new DefaultPieDataset();
        expenseData.forEach(pieDataset::setValue);

        JFreeChart pieChart = ChartFactory.createPieChart(
                "Expenses by Category",
                pieDataset,
                true,
                true,
                false
        );

        PiePlot plot = (PiePlot) pieChart.getPlot();
        plot.setExplodePercent("Groceries", 0.10); // Optional: Explode a specific section
        return new ChartPanel(pieChart);
    }

    // Method to create Bar Chart
    private JPanel createBarChart(Map<String, Double> expenseData) {
        DefaultCategoryDataset barDataset = new DefaultCategoryDataset();
        expenseData.forEach((category, amount) -> barDataset.addValue(amount, "Amount", category));

        JFreeChart barChart = ChartFactory.createBarChart(
                "Expenses by Category",
                "Category",
                "Amount",
                barDataset,
                org.jfree.chart.plot.PlotOrientation.VERTICAL,
                true,
                true,
                false
        );

        return new ChartPanel(barChart);
    }
/*
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ExpenseVisualizer visualizer = new ExpenseVisualizer("src/main/java/org/example/expenses.csv");
            visualizer.setVisible(true);
        });
    }

 */
}