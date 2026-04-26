package com.example.orders_service;

public class OrderDetails {


    private final int orderId;
    private final int orderItemId;
    private final int productId;
    private final String productName;
    private final double price;
    public OrderDetails(int orderId, int orderItemId, int productId, String productName, double price) {
        this.orderId = orderId;
        this.orderItemId = orderItemId;
        this.productId = productId;
        this.productName = productName;
        this.price = price;
    }
    public int getOrderId() {
        return orderId;
    }
    public int getOrderItemId() {
        return orderItemId;
    }
    public int getProductId() {
        return productId;
    }
    public String getProductName() {
        return productName;
    }
    public double getPrice() {
        return price;
    }

    
    
}
