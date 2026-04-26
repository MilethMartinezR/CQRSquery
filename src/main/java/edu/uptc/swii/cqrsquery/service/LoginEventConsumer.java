package edu.uptc.swii.cqrsquery.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import edu.uptc.swii.cqrsquery.model.Login;
import edu.uptc.swii.cqrsquery.utils.JsonUtils;

@Service
public class LoginEventConsumer {

    private final LoginService loginService;

    public LoginEventConsumer(LoginService loginService) {
        this.loginService = loginService;
    }

    @KafkaListener(topics = "add-login-topic", groupId = "customer-group")
    public void addLoginConsume(String message) {
        Login login = JsonUtils.fromJson(normalizeMessage(message), Login.class);
        loginService.addLogin(login);
    }

    @KafkaListener(topics = "update-login-topic", groupId = "customer-group")
    public void updateLoginConsume(String message) {
        Login login = JsonUtils.fromJson(normalizeMessage(message), Login.class);
        loginService.updateLogin(login);
    }

    @KafkaListener(topics = "delete-login-topic", groupId = "customer-group")
    public void deleteLoginConsume(String message) {
        Login login = JsonUtils.fromJson(normalizeMessage(message), Login.class);
        loginService.deleteLogin(login);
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