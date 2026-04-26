package com.example.orders_service;

public class OrderItem {


    private final int id;
    private final int orderId;
    private final int productId;
    public OrderItem(int id, int orderId, int productId) {
        this.id = id;
        this.orderId = orderId;
        this.productId = productId;
    }
    public int getId() {
        return id;
    }
    public int getOrderId() {
        return orderId;
    }
    public int getProductId() {
        return productId;
    }

    
    
}
