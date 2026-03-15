package com.example.Finance.controller;

import com.example.Finance.dto.*;
import com.example.Finance.service.BudgetService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/budgets")
public class BudgetController {

    private final BudgetService budgetService;

    public BudgetController(BudgetService budgetService) {
        this.budgetService = budgetService;
    }

    @PostMapping
    public BudgetDto createBudget(@Valid @RequestBody BudgetCreateRequest request) {
        return budgetService.createBudget(request);
    }

    @GetMapping("/{id}")
    public BudgetDto getBudget(@PathVariable Long id) {
        return budgetService.getBudgetById(id);
    }

    @GetMapping("/project/{projectId}")
    public Page<BudgetDto> getBudgetsByProject(
            @PathVariable Long projectId,
            @PageableDefault(size = 20, sort = "budgetId") Pageable pageable) {
        return budgetService.getBudgetsByProject(projectId, pageable);
    }

    @PutMapping("/{id}/planned")
    public BudgetDto updatePlanned(
            @PathVariable Long id,
            @Valid @RequestBody BudgetUpdatePlannedRequest request) {
        return budgetService.updatePlannedAmount(id, request);
    }

    @PutMapping("/{id}/actual")
    public BudgetDto updateActual(
            @PathVariable Long id,
            @Valid @RequestBody BudgetUpdateActualRequest request) {
        return budgetService.updateActualAmount(id, request);
    }

    @DeleteMapping("/{id}")
    public void deleteBudget(@PathVariable Long id) {
        budgetService.deleteBudget(id);
    }
}
