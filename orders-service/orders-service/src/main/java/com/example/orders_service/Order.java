package com.example.orders_service;

import java.util.Date;

public class Order {


    private final int id;
    private final int customerId;
    private final String creationDate;


    public Order(int id, int customerId, String creationDate) {
        this.id = id;
        this.customerId = customerId;
        this.creationDate = creationDate;
    }


    public int getId() {
        return id;
    }


    public int getCustomerId() {
        return customerId;
    }


    public String getCreationDate() {
        return creationDate;
    }

    
    
}
