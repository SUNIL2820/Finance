package com.example.Finance.service.impl;

import com.example.Finance.dto.ExpenseCreateRequest;
import com.example.Finance.dto.ExpenseDto;
import com.example.Finance.entity.*;
import com.example.Finance.exception.BusinessException;
import com.example.Finance.exception.ResourceNotFoundException;
import com.example.Finance.repository.BudgetRepository;
import com.example.Finance.repository.ExpenseRepository;
import com.example.Finance.repository.ProjectRepository;
import com.example.Finance.repository.UserRepository;
import com.example.Finance.service.ExpenseService;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class ExpenseServiceImpl implements ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;
    private final BudgetRepository budgetRepository;

    public ExpenseServiceImpl(ExpenseRepository expenseRepository,
            ProjectRepository projectRepository,
            UserRepository userRepository,
            BudgetRepository budgetRepository) {
        this.expenseRepository = expenseRepository;
        this.projectRepository = projectRepository;
        this.userRepository = userRepository;
        this.budgetRepository = budgetRepository;
    }

    @Override
    @Transactional
    public ExpenseDto createExpense(ExpenseCreateRequest request) {
        Project project = projectRepository.findById(request.getProjectId())
                .orElseThrow(() -> new ResourceNotFoundException("Project not found: " + request.getProjectId()));

        Expense expense = Expense.builder()
                .description(request.getDescription())
                .amount(request.getAmount())
                .date(request.getDate())
                .status(ExpenseStatus.PENDING)
                .project(project)
                .build();

        Expense saved = expenseRepository.save(expense);
        return toDto(saved);
    }

    @Override
    @Transactional
    public ExpenseDto approveExpense(Long expenseId, Long userId) {
        Expense expense = expenseRepository.findById(expenseId)
                .orElseThrow(() -> new ResourceNotFoundException("Expense not found: " + expenseId));

        if (expense.getStatus() != ExpenseStatus.PENDING) {
            throw new BusinessException("Only PENDING expenses can be approved");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + userId));

        // Update expense status & approver
        expense.setStatus(ExpenseStatus.APPROVED);
        expense.setApprovedByUser(user);

        // Business logic: update related budget actualAmount and variance
        Long projectId = expense.getProject().getProjectId();
        Budget budget = budgetRepository.findFirstByProject_ProjectIdOrderByBudgetIdDesc(projectId)
                .orElseThrow(() -> new BusinessException("No budget found for project: " + projectId));

        BigDecimal currentActual = budget.getActualAmount() != null ? budget.getActualAmount() : BigDecimal.ZERO;
        budget.setActualAmount(currentActual.add(expense.getAmount()));
        // variance auto recalculated via @PreUpdate

        // Both updates are within single transaction
        Budget savedBudget = budgetRepository.save(budget);
        Expense savedExpense = expenseRepository.save(expense);

        return toDto(savedExpense);
    }

    @Override
    @Transactional
    public ExpenseDto rejectExpense(Long expenseId) {
        Expense expense = expenseRepository.findById(expenseId)
                .orElseThrow(() -> new ResourceNotFoundException("Expense not found: " + expenseId));

        if (expense.getStatus() != ExpenseStatus.PENDING) {
            throw new BusinessException("Only PENDING expenses can be rejected");
        }

        expense.setStatus(ExpenseStatus.REJECTED);
        Expense saved = expenseRepository.save(expense);
        return toDto(saved);
    }

    @Override
    public Page<ExpenseDto> getExpensesByProject(Long projectId, Pageable pageable) {
        return expenseRepository.findByProject_ProjectId(projectId, pageable)
                .map(this::toDto);
    }

    @Override
    public Page<ExpenseDto> getPendingExpenses(Pageable pageable) {
        return expenseRepository.findByStatus(ExpenseStatus.PENDING, pageable)
                .map(this::toDto);
    }

    @Override
    @Transactional
    public void deleteExpense(Long id) {
        if (!expenseRepository.existsById(id)) {
            throw new ResourceNotFoundException("Expense not found: " + id);
        }
        expenseRepository.deleteById(id);
    }

    private ExpenseDto toDto(Expense expense) {
        Long approvedById = expense.getApprovedByUser() != null
                ? expense.getApprovedByUser().getUserId()
                : null;

        return ExpenseDto.builder()
                .expenseId(expense.getExpenseId())
                .description(expense.getDescription())
                .amount(expense.getAmount())
                .date(expense.getDate())
                .status(expense.getStatus())
                .projectId(expense.getProject().getProjectId())
                .approvedByUserId(approvedById)
                .build();
    }
}
