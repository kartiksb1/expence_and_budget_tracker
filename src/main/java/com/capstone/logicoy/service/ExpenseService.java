package com.capstone.logicoy.service;

import com.capstone.logicoy.entity.Expense;

import jakarta.validation.Valid;

public interface ExpenseService {

	Expense create(Expense expense);
    Expense get(Long id);
    Expense update(Long id, Expense expense);
    void delete(Long id);
}
