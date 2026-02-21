package com.kata.VickreyAuction.DTO;

public class ProductDTO {

    private String productName;

    private Integer price;

    public ProductDTO(String productName, Integer price) {
        this.productName = productName;
        this.price = price;
    }

    public ProductDTO(){}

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
