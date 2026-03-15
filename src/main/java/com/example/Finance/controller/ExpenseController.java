package com.example.Finance.controller;

import com.example.Finance.dto.ExpenseCreateRequest;
import com.example.Finance.dto.ExpenseDto;
import com.example.Finance.service.ExpenseService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/expenses")
public class ExpenseController {

    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    @PostMapping
    public ExpenseDto createExpense(@Valid @RequestBody ExpenseCreateRequest request) {
        return expenseService.createExpense(request);
    }

    @PutMapping("/{id}/approve/{userId}")
    public ExpenseDto approveExpense(@PathVariable Long id, @PathVariable Long userId) {
        return expenseService.approveExpense(id, userId);
    }

    @PutMapping("/{id}/reject")
    public ExpenseDto rejectExpense(@PathVariable Long id) {
        return expenseService.rejectExpense(id);
    }

    @GetMapping("/project/{projectId}")
    public Page<ExpenseDto> getExpensesByProject(
            @PathVariable Long projectId,
            @PageableDefault(size = 20, sort = "date") Pageable pageable) {
        return expenseService.getExpensesByProject(projectId, pageable);
    }

    @GetMapping("/pending")
    public Page<ExpenseDto> getPendingExpenses(
            @PageableDefault(size = 20, sort = "date") Pageable pageable) {
        return expenseService.getPendingExpenses(pageable);
    }

    @DeleteMapping("/{id}")
    public void deleteExpense(@PathVariable Long id) {
        expenseService.deleteExpense(id);
    }
}
