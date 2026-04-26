package com.example.product_catalog_service;

public class Product {


    private final int id;
    private final String name;
    private final String desc;
    private final double price;
    private final int qty;
    private final double ratings;

    public Product(int id, String name, String desc, double price, int qty, double ratings) {
        this.id = id;
        this.name = name;
        this.desc = desc;
        this.price = price;
        this.qty = qty;
        this.ratings = ratings;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDesc() {
        return desc;
    }

    public double getPrice() {
        return price;
    }

    public int getQty() {
        return qty;
    }

    public double getRatings() {
        return ratings;
    }

    

    
}
