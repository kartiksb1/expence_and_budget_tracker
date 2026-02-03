package com.capstone.logicoy.service;

import org.springframework.stereotype.Service;

import com.capstone.logicoy.entity.Expense;
import com.capstone.logicoy.repository.ExpenseRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ExpenseServiceImpl implements ExpenseService {

    private final ExpenseRepository repository;

    @Override
    public Expense create(Expense expense) {
        return repository.save(expense);
    }

    @Override
    public Expense get(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Expense not found"));
    }

    @Override
    public Expense update(Long id, Expense expense) {
        Expense existing = get(id);
        existing.setAmount(expense.getAmount());
        existing.setDescription(expense.getDescription());
        existing.setCategory(expense.getCategory());
        return repository.save(existing);
    }

    @Override
    public void delete(Long id) {
        repository.delete(get(id));
    }
}

