package com.fsociety.easypay;



import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import java.time.LocalDateTime;

@Entity
public class Payment {
    @Id
    private String id;
    private double amount;
    private String currency;
    private String status;
    private LocalDateTime createdAt;

    public Payment() {}

    public Payment(String id, double amount, String currency, String status) {
        this.id = id;
        this.amount = amount;
        this.currency = currency;
        this.status = status;
        this.createdAt = LocalDateTime.now(); // Час ставиться автоматично при створенні
    }
    public String getId() { return id; }
    public double getAmount() { return amount; }
    public String getCurrency() { return currency; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}