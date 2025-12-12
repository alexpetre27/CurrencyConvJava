package com.example.currconv.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class ConversionHistory {@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fromCurrency;
    private String toCurrency;
    private Double amount;
    private Double convertedAmount; 
    private LocalDateTime timestamp;
    public ConversionHistory() {
    }

    public ConversionHistory(String fromCurrency, String toCurrency, Double amount, Double convertedAmount, LocalDateTime timestamp) {
        this.fromCurrency = fromCurrency;
        this.toCurrency = toCurrency;
        this.amount = amount;
        this.convertedAmount = convertedAmount;
        this.timestamp = timestamp;
    }

    public Long getId() { return id; }
    public String getFromCurrency() { return fromCurrency; }
    public String getToCurrency() { return toCurrency; }
    public Double getAmount() { return amount; }
    public Double getConvertedAmount() { return convertedAmount; } 
    public LocalDateTime getTimestamp() { return timestamp; }
}
