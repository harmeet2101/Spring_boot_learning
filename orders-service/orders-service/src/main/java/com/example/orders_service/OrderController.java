package com.example.orders_service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class OrderController {

    @Autowired
    private RestTemplate restTemplate;

    private List<Order> orders = new ArrayList<>();
    private List<OrderItem> orderItems = new ArrayList<>();

    public OrderController() {

        Order order1 = new Order(1001, 1, "25-04-2026 12:30:00"); // rahul #1
        Order order2 = new Order(1002, 2, "23-04-2026 15:00:00"); // neha #1
        Order order3 = new Order(1003, 2, "24-04-2026 16:15:00"); // neha #2
        Order order4 = new Order(1004, 3, "26-04-2026 22:10:00"); // parul #1

        orders.add(order1);
        orders.add(order2);
        orders.add(order3);
        orders.add(order4);

        OrderItem orderItem_1 = new OrderItem(101, 1001, 100); // rahul 1
        OrderItem orderItem_2 = new OrderItem(201, 1001, 101); // rahul 1

        OrderItem orderItem_3 = new OrderItem(301, 1002, 102); // neha 1
        OrderItem orderItem_4 = new OrderItem(401, 1002, 103); // neha 1
        OrderItem orderItem_5 = new OrderItem(501, 1002, 104); // neha 1

        OrderItem orderItem_6 = new OrderItem(601, 1003, 101); // neha 2

        OrderItem orderItem_7 = new OrderItem(701, 1004, 103); // parul 1

        orderItems.add(orderItem_1);
        orderItems.add(orderItem_2);
        orderItems.add(orderItem_3);
        orderItems.add(orderItem_4);
        orderItems.add(orderItem_5);
        orderItems.add(orderItem_6);
        orderItems.add(orderItem_7);

    }

    @GetMapping("/orders/userId/{userId}")
    public ResponseEntity<List<OrderDetails>> getOrdersById(@PathVariable("userId") int userId) {

        Predicate<Order> filterById = order -> order.getCustomerId() == userId;

        List<Order> mOrders = this.orders.stream().filter(filterById).collect(Collectors.toList());
        List<OrderDetails> items = new ArrayList<>();
        for (int i = 0; i < mOrders.size(); i++) {

            Order order = mOrders.get(i);

            for (int k = 0; k < this.orderItems.size(); k++) {

                if (orderItems.get(k).getOrderId() == order.getId()) {

                    Product product = restTemplate.getForObject(
                            "http://localhost:8081/products/" + orderItems.get(k).getProductId(), Product.class);

                    items.add(
                            new OrderDetails(order.getId(), orderItems.get(k).getId(),product.getId(), product.getName(), product.getPrice()));
                }
            }

        }

        return new ResponseEntity<List<OrderDetails>>(items, HttpStatus.OK);
    }

}
