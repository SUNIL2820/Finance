package com.example.Finance.repository;

import com.example.Finance.entity.Budget;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BudgetRepository extends JpaRepository<Budget, Long> {

    Page<Budget> findByProject_ProjectId(Long projectId, Pageable pageable);

    Optional<Budget> findFirstByProject_ProjectIdOrderByBudgetIdDesc(Long projectId);
}