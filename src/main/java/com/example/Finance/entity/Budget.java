package com.example.Finance.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "budgets")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Budget {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long budgetId;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal plannedAmount;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal actualAmount;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal variance;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "project_id", nullable = false)
    @ToString.Exclude
    private Project project;

    @PrePersist
    @PreUpdate
    public void calculateVariance() {
        if (plannedAmount == null) {
            plannedAmount = BigDecimal.ZERO;
        }
        if (actualAmount == null) {
            actualAmount = BigDecimal.ZERO;
        }
        this.variance = plannedAmount.subtract(actualAmount);
    }
}