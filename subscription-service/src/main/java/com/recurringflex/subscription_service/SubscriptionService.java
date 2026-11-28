package com.recurringflex.subscription_service;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class SubscriptionService {

    private final SubscriptionRepository repository;
    private final PaymentClient paymentClient;

    public SubscriptionService(
            SubscriptionRepository repository,
            PaymentClient paymentClient) {

        this.repository = repository;
        this.paymentClient = paymentClient;
    }

    // Create subscription and process payment
    public Subscription createSubscription(Subscription subscription) {

        subscription.setStartDate(LocalDate.now());

        if (subscription.getEndDate() == null) {
            subscription.setEndDate(LocalDate.now().plusMonths(1));
        }

        subscription.setStatus(SubscriptionStatus.ACTIVE);

        // Save subscription first
        Subscription savedSubscription = repository.save(subscription);

        // Create payment request
        PaymentRequest paymentRequest = new PaymentRequest(
                savedSubscription.getUserId(),
                savedSubscription.getId(),
                savedSubscription.getPrice()
        );

        // Call Payment Service through Eureka
        paymentClient.processPayment(paymentRequest);

        return savedSubscription;
    }

    // Get all subscriptions
    public List<Subscription> getAllSubscriptions() {
        return repository.findAll();
    }

    // Get subscription by ID
    public Subscription getSubscriptionById(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Subscription not found with ID: " + id));
    }

    // Get subscriptions by user
    public List<Subscription> getSubscriptionsByUser(Long userId) {
        return repository.findByUserId(userId);
    }

    // Cancel subscription
    public Subscription cancelSubscription(Long id) {

        Subscription subscription = getSubscriptionById(id);

        subscription.setStatus(SubscriptionStatus.CANCELLED);

        return repository.save(subscription);
    }

    // Renew subscription
    public Subscription renewSubscription(Long id) {

        Subscription subscription = getSubscriptionById(id);

        subscription.setStartDate(LocalDate.now());
        subscription.setEndDate(LocalDate.now().plusMonths(1));
        subscription.setStatus(SubscriptionStatus.ACTIVE);

        return repository.save(subscription);
    }

    // Check expired subscriptions
    public void updateExpiredSubscriptions() {

        List<Subscription> subscriptions = repository.findAll();

        LocalDate today = LocalDate.now();

        for (Subscription subscription : subscriptions) {

            if (subscription.getEndDate() != null
                    && subscription.getEndDate().isBefore(today)
                    && subscription.getStatus() == SubscriptionStatus.ACTIVE) {

                subscription.setStatus(SubscriptionStatus.EXPIRED);

                repository.save(subscription);
            }
        }
    }

    // Automatically check every 60 seconds
    @Scheduled(fixedRate = 60000)
    public void checkExpiredSubscriptions() {
        updateExpiredSubscriptions();
    }
}