package com.example.Finance.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BudgetCreateRequest {

    @NotNull
    @PositiveOrZero
    private BigDecimal plannedAmount;

    @PositiveOrZero
    private BigDecimal actualAmount;

    @NotNull
    private Long projectId;
}