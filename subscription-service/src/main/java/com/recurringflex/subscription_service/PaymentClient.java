package com.recurringflex.subscription_service;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class PaymentClient {

    private final RestTemplate restTemplate;

    public PaymentClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public String processPayment(PaymentRequest request) {

        return restTemplate
                .postForObject(
                        "http://payment-service/payments",
                        request,
                        String.class
                );
    }
}