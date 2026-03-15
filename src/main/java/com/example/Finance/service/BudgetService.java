package com.example.Finance.service;

import com.example.Finance.dto.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface BudgetService {

    BudgetDto createBudget(BudgetCreateRequest request);

    BudgetDto getBudgetById(Long id);

    Page<BudgetDto> getBudgetsByProject(Long projectId, Pageable pageable);

    BudgetDto updatePlannedAmount(Long id, BudgetUpdatePlannedRequest request);

    BudgetDto updateActualAmount(Long id, BudgetUpdateActualRequest request);

    void deleteBudget(Long id);
}