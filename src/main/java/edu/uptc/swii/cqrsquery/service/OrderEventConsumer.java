package edu.uptc.swii.cqrsquery.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import edu.uptc.swii.cqrsquery.model.Order;
import edu.uptc.swii.cqrsquery.utils.JsonUtils;

@Service
public class OrderEventConsumer {

    private final OrderService orderService;

    public OrderEventConsumer(OrderService orderService) {
        this.orderService = orderService;
    }

    @KafkaListener(topics = "add-order-topic", groupId = "customer-group")
    public void addOrderConsume(String message) {
        Order order = JsonUtils.fromJson(normalizeMessage(message), Order.class);
        orderService.addOrder(order);
    }

    @KafkaListener(topics = "update-order-topic", groupId = "customer-group")
    public void updateOrderConsume(String message) {
        Order order = JsonUtils.fromJson(normalizeMessage(message), Order.class);
        orderService.updateOrder(order);
    }

    @KafkaListener(topics = "delete-order-topic", groupId = "customer-group")
    public void deleteOrderConsume(String message) {
        Order order = JsonUtils.fromJson(normalizeMessage(message), Order.class);
        orderService.deleteOrder(order);
    }

    private String normalizeMessage(String message) {
        String normalized = message.trim();
        if (normalized.startsWith("\"") && normalized.endsWith("\"") && normalized.length() > 1) {
            normalized = normalized.substring(1, normalized.length() - 1);
            normalized = normalized.replace("\\\"", "\"").replace("\\\\", "\\");
        }
        return normalized;
    }
}