package com.example.excelimporter.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Month;

@Entity
@Table(name = "fruit_price")
public class FruitPrice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String fruit;

    @Convert(converter = MonthAbbrevConverter.class)
    @Column(name = "month_abbrev", nullable = false, length = 3)
    private Month month;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    public FruitPrice() { }

    public FruitPrice(String fruit, Month month, BigDecimal price) {
        this.fruit = fruit;
        this.month  = month;
        this.price  = price;
    }

    public Long getId()                 { return id; }
    public void setId(Long id)          { this.id = id; }
    public String getFruit()            { return fruit; }
    public void setFruit(String fruit)  { this.fruit = fruit; }
    public Month getMonth()             { return month; }
    public void setMonth(Month month)   { this.month = month; }
    public BigDecimal getPrice()        { return price; }
    public void setPrice(BigDecimal p)  { this.price = p; }
}
