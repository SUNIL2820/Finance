package com.example.Finance.dto;

import com.example.Finance.entity.ExpenseStatus;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ExpenseDto {

    private Long expenseId;
    private String description;
    private BigDecimal amount;
    private LocalDate date;
    private ExpenseStatus status;
    private Long projectId;
    private Long approvedByUserId;
}
