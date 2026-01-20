package com.srujan.e_commerce.client;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Component
public class MockPaymentClient {

    private final RestTemplate restTemplate;

    public MockPaymentClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public void createPayment(String orderId, double amount) {
        Map<String, Object> body = new HashMap<>();
        body.put("orderId", orderId);
        body.put("amount", amount);

        restTemplate.postForObject(
                "http://localhost:8080/api/webhooks/payment",
                body,
                String.class
        );
    }
}
