package com.example.orderservicenew.service;

import com.example.orderservicenew.config.RabbitMQConfig;
import com.example.orderservicenew.model.Order;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Locale;
@Service
public class OrderEventPublisher {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    public void publishOrderCreated(Order order) {
        // Превращаем объект в JSON-строку
        String orderJson = String.format(
                Locale.US,
                "{" +
                        "\"id\":%d," +
                        "\"customerName\":\"%s\"," +
                        "\"customerEmail\":\"%s\"," +
                        "\"productName\":\"%s\"," +
                        "\"quantity\":%d," +
                        "\"price\":%.2f," +
                        "\"status\":\"%s\"" +
                        "}",
                order.getId(),
                order.getCustomerName(),
                order.getCustomerEmail(),
                order.getProductName(),
                order.getQuantity(),
                order.getPrice(),
                order.getStatus()
        );

        rabbitTemplate.convertAndSend(
                RabbitMQConfig.EXCHANGE_NAME,
                RabbitMQConfig.ROUTING_KEY,
                orderJson
        );

        System.out.println("[order-service] Событие ORDER_CREATED отправлено в RabbitMQ");
        System.out.println("   Заказ #" + order.getId() + " | Клиент: " + order.getCustomerName());
    }
}