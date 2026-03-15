package com.example.Finance.service.impl;

import com.example.Finance.dto.*;
import com.example.Finance.entity.Budget;
import com.example.Finance.entity.Project;
import com.example.Finance.exception.ResourceNotFoundException;
import com.example.Finance.repository.BudgetRepository;
import com.example.Finance.repository.ProjectRepository;
import com.example.Finance.service.BudgetService;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class BudgetServiceImpl implements BudgetService {

    private final BudgetRepository budgetRepository;
    private final ProjectRepository projectRepository;

    public BudgetServiceImpl(BudgetRepository budgetRepository,
            ProjectRepository projectRepository) {
        this.budgetRepository = budgetRepository;
        this.projectRepository = projectRepository;
    }

    @Override
    @Transactional
    public BudgetDto createBudget(BudgetCreateRequest request) {
        Project project = projectRepository.findById(request.getProjectId())
                .orElseThrow(() -> new ResourceNotFoundException("Project not found: " + request.getProjectId()));

        Budget budget = Budget.builder()
                .plannedAmount(request.getPlannedAmount())
                .actualAmount(request.getActualAmount() != null ? request.getActualAmount() : java.math.BigDecimal.ZERO)
                .project(project)
                .build();

        Budget saved = budgetRepository.save(budget);
        return toDto(saved);
    }

    @Override
    public BudgetDto getBudgetById(Long id) {
        Budget budget = budgetRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Budget not found: " + id));
        return toDto(budget);
    }

    @Override
    public Page<BudgetDto> getBudgetsByProject(Long projectId, Pageable pageable) {
        return budgetRepository.findByProject_ProjectId(projectId, pageable)
                .map(this::toDto);
    }

    @Override
    @Transactional
    public BudgetDto updatePlannedAmount(Long id, BudgetUpdatePlannedRequest request) {
        Budget budget = budgetRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Budget not found: " + id));
        budget.setPlannedAmount(request.getPlannedAmount());
        Budget saved = budgetRepository.save(budget);
        return toDto(saved);
    }

    @Override
    @Transactional
    public BudgetDto updateActualAmount(Long id, BudgetUpdateActualRequest request) {
        Budget budget = budgetRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Budget not found: " + id));
        budget.setActualAmount(request.getActualAmount());
        Budget saved = budgetRepository.save(budget);
        return toDto(saved);
    }

    @Override
    @Transactional
    public void deleteBudget(Long id) {
        if (!budgetRepository.existsById(id)) {
            throw new ResourceNotFoundException("Budget not found: " + id);
        }
        budgetRepository.deleteById(id);
    }

    private BudgetDto toDto(Budget budget) {
        return BudgetDto.builder()
                .budgetId(budget.getBudgetId())
                .plannedAmount(budget.getPlannedAmount())
                .actualAmount(budget.getActualAmount())
                .variance(budget.getVariance())
                .projectId(budget.getProject().getProjectId())
                .build();
    }
}