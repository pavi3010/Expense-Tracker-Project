package org.example;

import java.io.*;
import java.util.*;
import java.util.stream.Collectors;
import java.time.LocalDate;

 interface IncomeRepository{
    void save(Income income);
    void update(Income income);
    void delete(int incomeId);
    //List<Income> findByUserId(int userId);
    Income findById(int incomeId);
    void printAll();
}

public class IncomeRepositoryimpl implements IncomeRepository {
    private List<Income> incomes = new ArrayList<>();
    private int currentId = 1;
    private static final String CSV_FILE = "src/main/java/org/example/incomes.csv";

    public IncomeRepositoryimpl() {
        loadFromCSV();
    }

    // To save the entry
    public void save(Income income) {
        income.setIncomeId(currentId++);
        incomes.add(income);
        saveToCSV();
    }

    // To update the entry
    public void update(Income income) {
        for (int i = 0; i < incomes.size(); i++) {
            if (incomes.get(i).getIncomeId() == income.getIncomeId()) {
                incomes.set(i, income);
                saveToCSV();
                return;
            }
        }
        throw new RuntimeException("Income not found");
    }

    // To delete the entry
    public void delete(int incomeId) {
        incomes.removeIf(income -> income.getIncomeId() == incomeId);
        saveToCSV();
    }
/*
    // To find incomes by user ID
    public List<Income> findByUserId(int userId) {
        return incomes.stream()
                      .filter(income -> income.getUserId() == userId)
                      .collect(Collectors.toList());
    }
*/
    // To find income by income ID
    public Income findById(int incomeId) {
        return incomes.stream()
                      .filter(income -> income.getIncomeId() == incomeId)
                      .findFirst()
                      .orElse(null);
    }

    // Save incomes to CSV
    private void saveToCSV() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(CSV_FILE))) {
            for (Income income : incomes) {
                writer.write(income.toCSV());
                writer.newLine();
            }
        } catch (IOException e) {
            throw new RuntimeException("Error saving incomes to CSV", e);
        }
    }

    // Load incomes from CSV
    private void loadFromCSV() {
        incomes.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader(CSV_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                int incomeId = Integer.parseInt(data[0]);
                //int userId = Integer.parseInt(data[1]);
                String source = data[1];
                double amount = Double.parseDouble(data[2]);
                LocalDate date = LocalDate.parse(data[3]);

                Income income = new Income(incomeId, source, amount, date);
                incomes.add(income);

                // Update currentId to maintain uniqueness
                currentId = Math.max(currentId, incomeId + 1);
            }
        } catch (IOException e) {
            throw new RuntimeException("Error loading incomes from CSV", e);
        }
    }

    public void printAll(){
        for(Income income: incomes){
            System.out.println(income);
        }
    }
}
