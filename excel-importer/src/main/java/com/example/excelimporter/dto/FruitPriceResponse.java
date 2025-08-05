package com.example.excelimporter.dto;

import java.math.BigDecimal;

public class FruitPriceResponse {
    private final Long       id;
    private final String     fruit;
    private final String     month;
    private final BigDecimal price;
    private final String     environment;

    public FruitPriceResponse(Long id, String fruit, String month, BigDecimal price, String environment) {
        this.id          = id;
        this.fruit       = fruit;
        this.month       = month;
        this.price       = price;
        this.environment = environment;
    }

    public Long       getId()          { return id; }
    public String     getFruit()       { return fruit; }
    public String     getMonth()       { return month; }
    public BigDecimal getPrice()       { return price; }
    public String     getEnvironment() { return environment; }
}
