package com.aggregator.product_aggregator;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String price;
    private String sourceSite; // To track where the product came from

    protected Product() {}

    public Product(String name, String price, String sourceSite) {
        this.name = name;
        this.price = price;
        this.sourceSite = sourceSite;
    }

    public String getName(){ return name; }
    public String getPrice(){ return price; }
    public String getSourceSite(){ return sourceSite; }

    @Override
    public String toString() {
        return "Source: " + sourceSite + " | Product: " + name + " | Price: " + price;
    }
}