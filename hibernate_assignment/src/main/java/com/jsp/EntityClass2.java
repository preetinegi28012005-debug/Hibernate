package com.jsp;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class EntityClass2 {

    @Id
    private int productId;
    private String productName;
    private String productCategory;
    private double price;

    // getters and setters
    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductCategory() {
        return productCategory;
    }

    public void setProductCategory(String productCategory) {
        this.productCategory = productCategory;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "EntityClass2 [productId=" + productId +
               ", productName=" + productName +
               ", productCategory=" + productCategory +
               ", price=" + price + "]";
    }
}
