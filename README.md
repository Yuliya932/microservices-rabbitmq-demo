# Асинхронное взаимодействие микросервисов с RabbitMQ

Курсовая работа: реализация асинхронного взаимодействия микросервисов с использованием брокера сообщений RabbitMQ.

## Сервисы

- **order-service-new** — сервис заказов (порт 8080)
- **notification-service** — сервис уведомлений (порт 8081)

## Как запустить

### 1. Запустить RabbitMQ

Откройте командную строку и выполните:
docker run -d --name rabbitmq -p 5672:5672 -p 15672:15672 rabbitmq:management


### 2. Запустить сервисы

В IntelliJ IDEA запустите сначала `notification-service`, затем `order-service-new`.

### 3. Отправить тестовый запрос

В Postman отправьте POST-запрос:

- **URL:** `http://localhost:8080/api/orders`
- **Headers:** `Content-Type: application/json`
- **Body:**

```json
{
    "customerName": "Ольга Петровна",
    "customerEmail": "olga@example.com",
    "productName": "Кашемировый свитер",
    "quantity": 1,
    "price": 4500
}
## Технологии
Java 21

Spring Boot 3.2.x

RabbitMQ

Maven

Docker