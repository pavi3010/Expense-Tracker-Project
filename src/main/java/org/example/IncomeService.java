package org.example;

import java.util.List;

public class IncomeService {
    private IncomeRepository incomeRepository;

    public IncomeService(IncomeRepository incomeRepository) {
        this.incomeRepository = incomeRepository;
    }

    public void addIncome(Income income) {
        incomeRepository.save(income);
    }

    public void editIncome(Income income) {
        incomeRepository.update(income);
    }

    public void deleteIncome(int incomeId) {
        incomeRepository.delete(incomeId);
    }
/*
    public List<Income> getIncomesByUser(int userId) {
        return incomeRepository.findByUserId(userId);
    }


 */
    public Income getIncomeById(int incomeId) {
        return incomeRepository.findById(incomeId);
    }

    public void display_allIncomes(){
        incomeRepository.printAll();
    }
}
