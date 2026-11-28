package com.recurringflex.subscription_service;

public class PaymentRequest {

    private Long userId;
    private Long subscriptionId;
    private Double amount;

    public PaymentRequest() {
    }

    public PaymentRequest(Long userId, Long subscriptionId, Double amount) {
        this.userId = userId;
        this.subscriptionId = subscriptionId;
        this.amount = amount;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getSubscriptionId() {
        return subscriptionId;
    }

    public void setSubscriptionId(Long subscriptionId) {
        this.subscriptionId = subscriptionId;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }
}