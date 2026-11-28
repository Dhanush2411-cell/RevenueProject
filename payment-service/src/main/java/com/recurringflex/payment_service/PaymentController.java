package com.recurringflex.payment_service;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    private final PaymentService service;

    public PaymentController(PaymentService service) {
        this.service = service;
    }

    // Create/process payment
    @PostMapping
    public Payment processPayment(@RequestBody Payment payment) {
        return service.processPayment(payment);
    }

    // Get all payments
    @GetMapping
    public List<Payment> getAllPayments() {
        return service.getAllPayments();
    }

    // Get payment by ID
    @GetMapping("/{id}")
    public Payment getPayment(@PathVariable Long id) {
        return service.getPaymentById(id);
    }

    // Get payments by user
    @GetMapping("/user/{userId}")
    public List<Payment> getUserPayments(
            @PathVariable Long userId) {

        return service.getPaymentsByUser(userId);
    }

    // Get payments by subscription
    @GetMapping("/subscription/{subscriptionId}")
    public List<Payment> getSubscriptionPayments(
            @PathVariable Long subscriptionId) {

        return service.getPaymentsBySubscription(subscriptionId);
    }
}