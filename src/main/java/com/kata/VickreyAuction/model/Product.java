package com.kata.VickreyAuction.model;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "Product")
public class Product {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(name = "productName")
    private String productName;

    @Column(name = "price")
    private Integer price;

    public Product(String productName, Integer price) {
        this.productName = productName;
        this.price = price;
    }

    public Product(){};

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
