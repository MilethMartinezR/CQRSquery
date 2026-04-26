package edu.uptc.swii.cqrsquery.model;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.fasterxml.jackson.annotation.JsonProperty;

@Document(collection = "orders")
public class Order {

    @Id
    @JsonProperty("id")
    private Long id;

    @JsonProperty("customerDocument")
    private String customerDocument;

    @JsonProperty("orderNumber")
    private String orderNumber;

    @JsonProperty("description")
    private String description;

    @JsonProperty("quantity")
    private Integer quantity;

    @JsonProperty("orderDate")
    private LocalDateTime orderDate;

    @JsonProperty("totalAmount")
    private Double totalAmount;

    @JsonProperty("status")
    private String status;

    public Order() {
    }

    public Order(Long id, String customerDocument, String orderNumber, String description,
            Integer quantity, Double totalAmount, String status, LocalDateTime orderDate) {
        this.id = id;
        this.customerDocument = customerDocument;
        this.orderNumber = orderNumber;
        this.description = description;
        this.quantity = quantity;
        this.totalAmount = totalAmount;
        this.status = status;
        this.orderDate = orderDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCustomerDocument() {
        return customerDocument;
    }

    public void setCustomerDocument(String customerDocument) {
        this.customerDocument = customerDocument;
    }

    public String getOrderNumber() {
        return orderNumber;
    }

    public void setOrderNumber(String orderNumber) {
        this.orderNumber = orderNumber;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDateTime orderDate) {
        this.orderDate = orderDate;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Order [id=" + id + ", customerDocument=" + customerDocument + ", orderNumber=" + orderNumber
            + ", description=" + description + ", quantity=" + quantity + ", totalAmount=" + totalAmount
            + ", status=" + status + ", orderDate=" + orderDate + "]";
    }
}