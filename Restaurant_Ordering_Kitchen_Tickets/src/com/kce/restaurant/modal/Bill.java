package com.kce.restaurant.modal;

public class Bill {
    private static int billCount = 1;
    private int billId;
    private Order order;
    private double totalAmount;

    public Bill(Order order) {
        this.billId = billCount++;
        this.order = order;
        this.totalAmount = order.getTotal() * 1.10; // 10% service charge
    }

    public int getBillId() {
        return billId;
    }

    public Order getOrder() {
        return order;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public String toString() {
        return "Bill ID: " + billId + ", Order ID: " + order.getOrderId() + ", Total: Rs." + totalAmount;
    }
}
