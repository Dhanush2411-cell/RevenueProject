package com.recurringflex.subscription_service;

import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("/subscriptions")
public class SubscriptionController {

    private final SubscriptionService service;

    public SubscriptionController(SubscriptionService service) {
        this.service = service;
    }  

    @PostMapping
public Subscription createSubscription(
        @RequestBody Subscription subscription) {

    return service.createSubscription(subscription);
}

    @GetMapping
    public List<Subscription> getAllSubscriptions() {
        return service.getAllSubscriptions();
    }

    @GetMapping("/{id}")
    public Subscription getSubscription(
            @PathVariable Long id) {

        return service.getSubscriptionById(id);
    }

    @GetMapping("/user/{userId}")
    public List<Subscription> getUserSubscriptions(
            @PathVariable Long userId) {

        return service.getSubscriptionsByUser(userId);
    }

    @PutMapping("/{id}/cancel")
    public Subscription cancelSubscription(
            @PathVariable Long id) {

        return service.cancelSubscription(id);
    }

    @PutMapping("/{id}/renew")
    public Subscription renewSubscription(
            @PathVariable Long id) {

        return service.renewSubscription(id);
    }
}