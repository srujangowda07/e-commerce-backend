package com.srujan.e_commerce.service;

import com.srujan.e_commerce.client.MockPaymentClient;
import com.srujan.e_commerce.model.Payment;
import com.srujan.e_commerce.repository.PaymentRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class PaymentService {

    private final PaymentRepository repository;
    private final MockPaymentClient client;

    public PaymentService(PaymentRepository repository, MockPaymentClient client) {
        this.repository = repository;
        this.client = client;
    }

    public Payment create(String orderId, double amount) {
        Payment payment = new Payment();
        payment.setOrderId(orderId);
        payment.setAmount(amount);
        payment.setStatus("PENDING");
        payment.setCreatedAt(Instant.now());

        Payment saved = repository.save(payment);
        client.createPayment(orderId, amount);
        return saved;
    }

    public void update(String orderId, String status) {
        Payment payment = repository.findByOrderId(orderId);
        if (payment != null) {
            payment.setStatus(status);
            repository.save(payment);
        }
    }
}
