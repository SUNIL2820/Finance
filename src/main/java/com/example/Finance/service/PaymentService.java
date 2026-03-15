package com.example.Finance.service;

import com.example.Finance.dto.PaymentCreateRequest;
import com.example.Finance.dto.PaymentDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface PaymentService {

    PaymentDto createPayment(PaymentCreateRequest request);

    PaymentDto markPaymentSuccess(Long paymentId);

    PaymentDto markPaymentFailed(Long paymentId);

    Page<PaymentDto> getPaymentsByInvoice(Long invoiceId, Pageable pageable);

    void deletePayment(Long id);
}
