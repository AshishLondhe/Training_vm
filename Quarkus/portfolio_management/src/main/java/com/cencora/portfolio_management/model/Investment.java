package com.cencora.portfolio_management.model;

//import java.lang.reflect.Type;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Investment {

    @Id
    private String id;

    @Enumerated(EnumType.STRING)
    private Type type;   // Bond, Fund, Share, Crypto, FD

    private String description;

    private LocalDate date;

    private Double buyingPrice;

    private Double currentPrice;

    // --- Constructors ---
    public Investment() {
    }

    public Investment(String id, Type type, String description, LocalDate date,
                      Double buyingPrice, Double currentPrice) {
        this.id = id;
        this.type = type;
        this.description = description;
        this.date = date;
        this.buyingPrice = buyingPrice;
        this.currentPrice = currentPrice;
    }

    // --- Getters and Setters ---
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Type getType() {
        return type;
    }

    public void setType(Type type) {
        this.type = type;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Double getBuyingPrice() {
        return buyingPrice;
    }

    public void setBuyingPrice(Double buyingPrice) {
        this.buyingPrice = buyingPrice;
    }

    public Double getCurrentPrice() {
        return currentPrice;
    }

    public void setCurrentPrice(Double currentPrice) {
        this.currentPrice = currentPrice;
    }

    @Override
    public String toString() {
        return "Investment{" +
                "id='" + id + '\'' +
                ", type=" + type +
                ", description='" + description + '\'' +
                ", date=" + date +
                ", buyingPrice=" + buyingPrice +
                ", currentPrice=" + currentPrice +
                '}';
    }
}

