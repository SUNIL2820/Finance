package com.example.Finance.service.impl;

import com.example.Finance.dto.PaymentCreateRequest;
import com.example.Finance.dto.PaymentDto;
import com.example.Finance.entity.Invoice;
import com.example.Finance.entity.Payment;
import com.example.Finance.entity.PaymentStatus;
import com.example.Finance.exception.ResourceNotFoundException;
import com.example.Finance.repository.InvoiceRepository;
import com.example.Finance.repository.PaymentRepository;
import com.example.Finance.service.PaymentService;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final InvoiceRepository invoiceRepository;

    public PaymentServiceImpl(PaymentRepository paymentRepository,
            InvoiceRepository invoiceRepository) {
        this.paymentRepository = paymentRepository;
        this.invoiceRepository = invoiceRepository;
    }

    @Override
    @Transactional
    public PaymentDto createPayment(PaymentCreateRequest request) {
        Invoice invoice = invoiceRepository.findById(request.getInvoiceId())
                .orElseThrow(() -> new ResourceNotFoundException("Invoice not found: " + request.getInvoiceId()));

        Payment payment = Payment.builder()
                .amount(request.getAmount())
                .date(request.getDate())
                .status(PaymentStatus.INITIATED)
                .invoice(invoice)
                .build();

        Payment saved = paymentRepository.save(payment);
        return toDto(saved);
    }

    @Override
    @Transactional
    public PaymentDto markPaymentSuccess(Long paymentId) {
        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found: " + paymentId));

        payment.setStatus(PaymentStatus.SUCCESS);
        Payment saved = paymentRepository.save(payment);
        return toDto(saved);
    }

    @Override
    @Transactional
    public PaymentDto markPaymentFailed(Long paymentId) {
        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found: " + paymentId));

        payment.setStatus(PaymentStatus.FAILED);
        Payment saved = paymentRepository.save(payment);
        return toDto(saved);
    }

    @Override
    public Page<PaymentDto> getPaymentsByInvoice(Long invoiceId, Pageable pageable) {
        return paymentRepository.findByInvoice_InvoiceId(invoiceId, pageable)
                .map(this::toDto);
    }

    @Override
    @Transactional
    public void deletePayment(Long id) {
        if (!paymentRepository.existsById(id)) {
            throw new ResourceNotFoundException("Payment not found: " + id);
        }
        paymentRepository.deleteById(id);
    }

    private PaymentDto toDto(Payment payment) {
        return PaymentDto.builder()
                .paymentId(payment.getPaymentId())
                .amount(payment.getAmount())
                .date(payment.getDate())
                .status(payment.getStatus())
                .invoiceId(payment.getInvoice().getInvoiceId())
                .build();
    }
}
