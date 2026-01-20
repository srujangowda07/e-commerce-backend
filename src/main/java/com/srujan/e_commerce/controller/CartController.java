package com.srujan.e_commerce.controller;

import com.srujan.e_commerce.dto.AddToCartRequest;
import com.srujan.e_commerce.model.CartItem;
import com.srujan.e_commerce.service.CartService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    private final CartService service;

    public CartController(CartService service) {
        this.service = service;
    }

    @PostMapping("/add")
    public CartItem add(@RequestBody AddToCartRequest request) {
        return service.addToCart(
                request.getUserId(),
                request.getProductId(),
                request.getQuantity()
        );
    }

    @GetMapping("/{userId}")
    public List<CartItem> get(@PathVariable String userId) {
        return service.getCart(userId);
    }

    @DeleteMapping("/{userId}/clear")
    public void clear(@PathVariable String userId) {
        service.clearCart(userId);
    }
}
