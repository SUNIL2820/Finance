package com.example.Finance.service;

import com.example.Finance.dto.ExpenseCreateRequest;
import com.example.Finance.dto.ExpenseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ExpenseService {

    ExpenseDto createExpense(ExpenseCreateRequest request);

    ExpenseDto approveExpense(Long expenseId, Long userId);

    ExpenseDto rejectExpense(Long expenseId);

    Page<ExpenseDto> getExpensesByProject(Long projectId, Pageable pageable);

    Page<ExpenseDto> getPendingExpenses(Pageable pageable);

    void deleteExpense(Long id);
}
