package com.example.fruit_total_service.dto;

import java.math.BigDecimal;

/**
 * What we return from this service.
 */
public class FruitTotalPriceResponse {
    private Long id;
    private String fruit;
    private String month;
    private BigDecimal price;
    private BigDecimal quantity;
    private BigDecimal totalPrice;
    private String environment;

    public FruitTotalPriceResponse() { }

    public FruitTotalPriceResponse(Long id,
                                   String fruit,
                                   String month,
                                   BigDecimal price,
                                   BigDecimal quantity,
                                   BigDecimal totalPrice,
                                   String environment) {
        this.id = id;
        this.fruit = fruit;
        this.month = month;
        this.price = price;
        this.quantity = quantity;
        this.totalPrice = totalPrice;
        this.environment = environment;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFruit() { return fruit; }
    public void setFruit(String fruit) { this.fruit = fruit; }

    public String getMonth() { return month; }
    public void setMonth(String month) { this.month = month; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public BigDecimal getQuantity() { return quantity; }
    public void setQuantity(BigDecimal quantity) { this.quantity = quantity; }

    public BigDecimal getTotalPrice() { return totalPrice; }
    public void setTotalPrice(BigDecimal totalPrice) { this.totalPrice = totalPrice; }

    public String getEnvironment() { return environment; }
    public void setEnvironment(String environment) { this.environment = environment; }
}

