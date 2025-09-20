package org.example;

import java.time.LocalDate;

public class Income {
    private int incomeId;
    //private int userId;
    private String source;
    private double amount;
    private LocalDate date;

    public Income() {}

    public Income(int incomeId, String source, double amount, LocalDate date) {
        this.incomeId = incomeId;
        //this.userId = userId;
        this.source = source;
        this.amount = amount;
        this.date = date;
    }

    public int getIncomeId() {
        return incomeId;
    }

    public void setIncomeId(int incomeId) {
        this.incomeId = incomeId;
    }
/*
    public int getUserId() {
        return userId;
    }

 */
/*
    public void setUserId(int userId) {
        this.userId = userId;
    }

 */

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String toCSV() {
        return incomeId  + "," + source + "," + amount + "," + date;
    }
    @Override
    public String toString() {
        return "Income{" +
                "incomeId=" + incomeId +
                ", source='" + source + '\'' +
                ", amount=" + amount +
                ", date=" + date +
                '}';
    }
}
