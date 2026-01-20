package com.srujan.e_commerce.controller;

import com.srujan.e_commerce.dto.PaymentRequest;
import com.srujan.e_commerce.model.Payment;
import com.srujan.e_commerce.service.PaymentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService service;

    public PaymentController(PaymentService service) {
        this.service = service;
    }

    @PostMapping("/create")
    public Payment create(@RequestBody PaymentRequest request) {
        return service.create(request.getOrderId(), request.getAmount());
    }
}
