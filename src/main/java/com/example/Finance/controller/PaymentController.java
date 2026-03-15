package com.example.Finance.controller;

import com.example.Finance.dto.PaymentCreateRequest;
import com.example.Finance.dto.PaymentDto;
import com.example.Finance.service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping
    public PaymentDto createPayment(@Valid @RequestBody PaymentCreateRequest request) {
        return paymentService.createPayment(request);
    }

    @PutMapping("/{id}/success")
    public PaymentDto markSuccess(@PathVariable Long id) {
        return paymentService.markPaymentSuccess(id);
    }

    @PutMapping("/{id}/failed")
    public PaymentDto markFailed(@PathVariable Long id) {
        return paymentService.markPaymentFailed(id);
    }

    @GetMapping("/invoice/{invoiceId}")
    public Page<PaymentDto> getPaymentsByInvoice(
            @PathVariable Long invoiceId,
            @PageableDefault(size = 20, sort = "date") Pageable pageable) {
        return paymentService.getPaymentsByInvoice(invoiceId, pageable);
    }

    @DeleteMapping("/{id}")
    public void deletePayment(@PathVariable Long id) {
        paymentService.deletePayment(id);
    }
}
