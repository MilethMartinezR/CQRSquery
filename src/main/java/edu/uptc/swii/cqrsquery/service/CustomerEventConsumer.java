package edu.uptc.swii.cqrsquery.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import edu.uptc.swii.cqrsquery.dto.CustomerEventPayload;
import edu.uptc.swii.cqrsquery.model.Customer;
import edu.uptc.swii.cqrsquery.model.Login;
import edu.uptc.swii.cqrsquery.utils.JsonUtils;

@Service
public class CustomerEventConsumer {

    @Autowired
    private CustomerService customerService;

    @Autowired
    private LoginService loginService;

    @KafkaListener(topics = "add-customer-topic", groupId = "customer-group")
    public void addCustomerConsume(String message) {
        String normalizedMessage = normalizeMessage(message);
        System.out.println("Add Customer - Received Message: " + normalizedMessage);
        CustomerEventPayload payload = JsonUtils.fromJson(normalizedMessage, CustomerEventPayload.class);
        Customer customer = new Customer(payload.getDocument(), payload.getFirstname(), payload.getLastname(),
                payload.getAddress(), payload.getPhone(), payload.getEmail());
        customerService.addCustomer(customer);

        if (payload.getPassword() != null && !payload.getPassword().isBlank()) {
            Login login = new Login(payload.getDocument(), payload.getEmail(), payload.getPassword());
            loginService.addLogin(login);
        }
    }

    @KafkaListener(topics = "update-customer-topic", groupId = "customer-group")
    public void updateCustomerConsume(String message) {
        String normalizedMessage = normalizeMessage(message);
        System.out.println("Update Customer - Received Message: " + normalizedMessage);
        Customer customer = JsonUtils.fromJson(normalizedMessage, Customer.class);
        customerService.updateCustomer(customer);
    }

    @KafkaListener(topics = "delete-customer-topic", groupId = "customer-group")
    public void deleteCustomerConsume(String message) {
        String normalizedMessage = normalizeMessage(message);
        System.out.println("Delete Customer - Received Message: " + normalizedMessage);
        Customer customer = JsonUtils.fromJson(normalizedMessage, Customer.class);
        customerService.deleteCustomer(customer);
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
