package com.example.notificationservice.listener;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class NotificationListener {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @RabbitListener(queues = "order.notifications")
    public void handleOrderCreated(String message) {
        try {
            // Парсим JSON в Map (ключ-значение)
            Map<String, Object> order = objectMapper.readValue(message, Map.class);

            // Достаём значения из JSON
            Long id = ((Number) order.get("id")).longValue();
            String customerName = (String) order.get("customerName");
            String customerEmail = (String) order.get("customerEmail");
            String productName = (String) order.get("productName");
            Integer quantity = (Integer) order.get("quantity");
            Double price = (Double) order.get("price");
            String status = (String) order.get("status");

            // Выводим красивое сообщение
            System.out.println("\n" + "=".repeat(60));
            System.out.println("[notification-service] ПОЛУЧЕНО СОБЫТИЕ ORDER_CREATED");
            System.out.println("=".repeat(60));
            System.out.println("   ID заказа: " + id);
            System.out.println("   Клиент: " + customerName);
            System.out.println("   Email: " + customerEmail);
            System.out.println("   Товар: " + productName);
            System.out.println("   Количество: " + quantity);
            System.out.println("   Сумма: " + price + " ₽");
            System.out.println("   Статус: " + status);

            // Эмуляция отправки письма
            System.out.println("\nОтправляем email на: " + customerEmail);
            System.out.println("Тема: Ваш заказ #" + id + " принят в обработку!");
            System.out.println("Текст: Здравствуйте, " + customerName + "! Спасибо за заказ в магазине «Свитерок»!");
            System.out.println("[notification-service] Письмо успешно отправлено (эмуляция)");
            System.out.println("=".repeat(60) + "\n");

        } catch (Exception e) {
            System.err.println("Ошибка парсинга сообщения: " + e.getMessage());
            System.err.println("   Сообщение: " + message);
        }
    }
}