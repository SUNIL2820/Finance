package com.example.Finance.repository;

import com.example.Finance.entity.Expense;
import com.example.Finance.entity.ExpenseStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    Page<Expense> findByProject_ProjectId(Long projectId, Pageable pageable);

    Page<Expense> findByStatus(ExpenseStatus status, Pageable pageable);
}