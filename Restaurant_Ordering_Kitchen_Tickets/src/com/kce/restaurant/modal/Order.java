package com.kce.restaurant.modal;

import java.util.ArrayList;

public class Order {
    private static int orderCount = 1;
    private int orderId;
    private Customer customer;
    private ArrayList<MenuItem> items;

    public Order(Customer customer) {
        this.customer = customer;
        this.items = new ArrayList<>();
        this.orderId = orderCount++; 
    }

    public void addItem(MenuItem item) {
        items.add(item);
    }

    public double getTotal() {
        double sum = 0;
        for (MenuItem m : items) {
            sum += m.getPrice();
        }
        return sum;
    }

    public int getOrderId() { 
        return orderId;
    }

    public String toString() {
        return "Order ID: " + orderId + " for " + customer.getName() + " Total: Rs." + getTotal();
    }
}
