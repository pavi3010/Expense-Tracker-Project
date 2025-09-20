package org.example;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PiePlot;
import org.jfree.chart.renderer.category.BarRenderer;
import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.data.general.DefaultPieDataset;

import javax.swing.*;
import java.awt.*;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class IncomeTracker extends JFrame {

    public IncomeTracker(String filePath) {
        setTitle("Income Tracker");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Load and process data
        Map<String, Double> incomeData = loadIncomeData(filePath);

        // Create charts
        JPanel pieChartPanel = createPieChart(incomeData);
        JPanel barChartPanel = createBarChart(incomeData);

        // Set up layout
        setLayout(new GridLayout(1, 2));
        add(pieChartPanel);
        add(barChartPanel);
    }

    // Method to load and aggregate incomes from CSV
    private Map<String, Double> loadIncomeData(String filePath) {
        Map<String, Double> incomeData = new HashMap<>();

        try (CSVReader reader = new CSVReader(new FileReader(filePath))) {
            reader.skip(1); // Skip header line, if there is one

            incomeData = reader.readAll().stream()
                    .collect(Collectors.groupingBy(
                            row -> row[1], // Use Category (third column) as the key
                            Collectors.summingDouble(row -> Double.parseDouble(row[2])) // Sum Amount (fourth column)
                    ));
        } catch (IOException e) {
            e.printStackTrace();
        } catch (CsvException e) {
            throw new RuntimeException(e);
        }
        return incomeData;
    }

    // Method to create Pie Chart
    private JPanel createPieChart(Map<String, Double> incomeData) {
        DefaultPieDataset pieDataset = new DefaultPieDataset();
        incomeData.forEach(pieDataset::setValue);

        JFreeChart pieChart = ChartFactory.createPieChart(
                "Income by Category",
                pieDataset,
                true,
                true,
                false
        );

        PiePlot plot = (PiePlot) pieChart.getPlot();
        return new ChartPanel(pieChart);
    }

    // Method to create Bar Chart
    private JPanel createBarChart(Map<String, Double> incomeData) {
        DefaultCategoryDataset barDataset = new DefaultCategoryDataset();
        incomeData.forEach((category, amount) -> barDataset.addValue(amount, "Amount", category));

        JFreeChart barChart = ChartFactory.createBarChart(
                "Income by Category",
                "Category",
                "Amount",
                barDataset,
                org.jfree.chart.plot.PlotOrientation.VERTICAL,
                true,
                true,
                false
        );

        // Set the bar color to blue
        var plot = barChart.getCategoryPlot();
        BarRenderer renderer = (BarRenderer) plot.getRenderer();
        renderer.setSeriesPaint(0, Color.BLUE);

        return new ChartPanel(barChart);
    }

//    public static void main(String[] args) {
//        SwingUtilities.invokeLater(() -> {
//            IncomeTracker tracker = new IncomeTracker("src/main/java/org/example/incomes.csv");
//            tracker.setVisible(true);
//        });
//    }
}

