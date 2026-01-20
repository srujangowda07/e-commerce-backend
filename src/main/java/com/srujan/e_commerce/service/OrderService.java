package com.srujan.e_commerce.service;

import com.srujan.e_commerce.model.CartItem;
import com.srujan.e_commerce.model.Order;
import com.srujan.e_commerce.model.OrderItem;
import com.srujan.e_commerce.model.Product;
import com.srujan.e_commerce.repository.CartRepository;
import com.srujan.e_commerce.repository.OrderRepository;
import com.srujan.e_commerce.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final CartRepository cartRepository;
    private final ProductRepository productRepository;

    public OrderService(OrderRepository orderRepository,
                        CartRepository cartRepository,
                        ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.cartRepository = cartRepository;
        this.productRepository = productRepository;
    }

    public Order createOrder(String userId) {
        List<CartItem> cartItems = cartRepository.findByUserId(userId);
        if (cartItems.isEmpty()) {
            return null;
        }

        double total = 0;
        List<OrderItem> orderItems = new ArrayList<>();

        for (CartItem cart : cartItems) {
            Product product = productRepository.findById(cart.getProductId()).orElse(null);
            if (product == null || product.getStock() < cart.getQuantity()) {
                return null;
            }

            OrderItem item = new OrderItem();
            item.setProductId(product.getId());
            item.setQuantity(cart.getQuantity());
            item.setPrice(product.getPrice());

            orderItems.add(item);
            total += product.getPrice() * cart.getQuantity();

            product.setStock(product.getStock() - cart.getQuantity());
            productRepository.save(product);
        }

        Order order = new Order();
        order.setUserId(userId);
        order.setTotalAmount(total);
        order.setStatus("CREATED");
        order.setCreatedAt(Instant.now());
        order.setItems(orderItems);

        cartRepository.deleteByUserId(userId);

        return orderRepository.save(order);
    }

    public Order getOrder(String id) {
        return orderRepository.findById(id).orElse(null);
    }

    public void updateStatus(String orderId, String status) {
        Order order = orderRepository.findById(orderId).orElse(null);
        if (order != null) {
            order.setStatus(status);
            orderRepository.save(order);
        }
    }

    public List<Order> getOrdersByUser(String userId) {
        return orderRepository.findByUserId(userId);
    }
}


