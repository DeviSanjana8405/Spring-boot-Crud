
package com.example.dto;

import jakarta.validation.constraints.Digits;

import java.math.BigDecimal;

public class ProductResponse {
    private Long prodId;
    private String name;
    private BigDecimal price;

    public ProductResponse() {}

    public ProductResponse(Long prodId, String name, BigDecimal price) {
        this.prodId = prodId;
        this.name = name;
        this.price = price;
    }

    // Getters/Setters
    public Long getProdId() { return prodId; }
    public void setProdId(Long prodId) { this.prodId = prodId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
}
