package com.recurringflex.payment_service;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PaymentService {

    private final PaymentRepository repository;

    public PaymentService(PaymentRepository repository) {
        this.repository = repository;
    }

    // Process a mock payment
    public Payment processPayment(Payment payment) {

        payment.setPaymentDate(LocalDateTime.now());

        // Mock payment succeeds
        payment.setStatus(PaymentStatus.SUCCESS);

        return repository.save(payment);
    }

    // Get all payments
    public List<Payment> getAllPayments() {
        return repository.findAll();
    }

    // Get payment by ID
    public Payment getPaymentById(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Payment not found with ID: " + id));
    }

    // Get payments by user
    public List<Payment> getPaymentsByUser(Long userId) {
        return repository.findByUserId(userId);
    }

    // Get payments by subscription
    public List<Payment> getPaymentsBySubscription(Long subscriptionId) {
        return repository.findBySubscriptionId(subscriptionId);
    }
}