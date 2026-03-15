package com.example.Finance.repository;

import com.example.Finance.entity.Payment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

    Page<Payment> findByInvoice_InvoiceId(Long invoiceId, Pageable pageable);
}