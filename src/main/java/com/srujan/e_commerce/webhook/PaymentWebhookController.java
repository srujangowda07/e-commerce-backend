package com.srujan.e_commerce.webhook;

import com.srujan.e_commerce.dto.PaymentWebhookRequest;
import com.srujan.e_commerce.service.OrderService;
import com.srujan.e_commerce.service.PaymentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/webhooks")
public class PaymentWebhookController {

    private final OrderService orderService;
    private final PaymentService paymentService;

    public PaymentWebhookController(OrderService orderService, PaymentService paymentService) {
        this.orderService = orderService;
        this.paymentService = paymentService;
    }

    @PostMapping("/payment")
    public void handle(@RequestBody PaymentWebhookRequest request) {
        paymentService.update(request.getOrderId(), "SUCCESS");
        orderService.updateStatus(request.getOrderId(), "PAID");
    }
}
