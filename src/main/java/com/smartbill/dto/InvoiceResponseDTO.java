package com.smartbill.dto;

import com.smartbill.entity.Customer;
import com.smartbill.entity.User;
import java.time.LocalDateTime;
import java.util.List;

public class InvoiceResponseDTO {
    private Long id;
    private Customer customer;
    private User user;
    private List<InvoiceProductDTO> products;
    private Double totalAmount;
    private LocalDateTime createdAt;

    public InvoiceResponseDTO() {}

    public InvoiceResponseDTO(Long id, Customer customer, User user, List<InvoiceProductDTO> products, Double totalAmount, LocalDateTime createdAt) {
        this.id = id;
        this.customer = customer;
        this.user = user;
        this.products = products;
        this.totalAmount = totalAmount;
        this.createdAt = createdAt;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public List<InvoiceProductDTO> getProducts() { return products; }
    public void setProducts(List<InvoiceProductDTO> products) { this.products = products; }

    public Double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(Double totalAmount) { this.totalAmount = totalAmount; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
