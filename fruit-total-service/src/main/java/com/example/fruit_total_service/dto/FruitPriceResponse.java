package com.example.fruit_total_service.dto;

import java.math.BigDecimal;

/**
 * Matches the JSON returned by the Fruit‑Month‑Price microservice.
 */
public class FruitPriceResponse {
    private Long id;
    private String fruit;
    private String month;
    private BigDecimal price;
    private String environment;

    public FruitPriceResponse() { }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFruit() { return fruit; }
    public void setFruit(String fruit) { this.fruit = fruit; }

    public String getMonth() { return month; }
    public void setMonth(String month) { this.month = month; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public String getEnvironment() { return environment; }
    public void setEnvironment(String environment) { this.environment = environment; }
}

