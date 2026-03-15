package com.example.Finance.dto;

import com.example.Finance.entity.PaymentStatus;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentDto {

    private Long paymentId;
    private BigDecimal amount;
    private LocalDate date;
    private PaymentStatus status;
    private Long invoiceId;
}