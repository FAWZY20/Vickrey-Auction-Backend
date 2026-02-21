package com.kata.VickreyAuction.DTO;

import jakarta.persistence.Column;

public class ProductCreateDTO {

    private String productName;

    private Integer price;

    public ProductCreateDTO(String productName, Integer price) {
        this.productName = productName;
        this.price = price;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Integer getPrice() {
        return price;
    }

    public void setPrice(Integer price) {
        this.price = price;
    }
}
