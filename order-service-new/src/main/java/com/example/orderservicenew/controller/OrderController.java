package com.example.orderservicenew.controller;

import com.example.orderservicenew.dto.OrderRequest;
import com.example.orderservicenew.model.Order;
import com.example.orderservicenew.service.OrderEventPublisher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderEventPublisher eventPublisher;

    private final AtomicLong idGenerator = new AtomicLong(1);

    @PostMapping
    public Order createOrder(@RequestBody OrderRequest request) {
        // Создаём заказ со статусом PENDING
        Order order = new Order();
        order.setId(idGenerator.getAndIncrement());
        order.setCustomerName(request.getCustomerName());
        order.setCustomerEmail(request.getCustomerEmail());
        order.setProductName(request.getProductName());
        order.setQuantity(request.getQuantity());
        order.setPrice(request.getPrice());
        order.setStatus("PENDING");

        // Публикуем событие в RabbitMQ
        eventPublisher.publishOrderCreated(order);

        return order;
    }
}