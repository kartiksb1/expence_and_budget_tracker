package com.capstone.logicoy.controller;

import java.security.Provider.Service;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.capstone.logicoy.dto.ExpenseResponse;
import com.capstone.logicoy.entity.Expense;
import com.capstone.logicoy.service.ExpenseService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/expense")
@RequiredArgsConstructor
public class ExpenceController {
	
	private final ExpenseService expenseService;
	
	 @PostMapping
	    public ResponseEntity<Expense> create(@Valid @RequestBody Expense expense) {
	        return ResponseEntity.status(HttpStatus.CREATED).body(expenseService.create(expense));
	    }

	    @GetMapping("/{id}")
	    public ResponseEntity<Expense> get(@PathVariable Long id) {
	        return ResponseEntity.ok(expenseService.get(id));
	    }

	    @PutMapping("/{id}")
	    public ResponseEntity<Expense> update(
	            @PathVariable Long id,
	            @Valid @RequestBody Expense expense) {
	        return ResponseEntity.ok(expenseService.update(id, expense));
	    }

	    @DeleteMapping("/{id}")
	    public ResponseEntity<Void> delete(@PathVariable Long id) {
	    	expenseService.delete(id);
	        return ResponseEntity.noContent().build(); // 204
	    }
}
