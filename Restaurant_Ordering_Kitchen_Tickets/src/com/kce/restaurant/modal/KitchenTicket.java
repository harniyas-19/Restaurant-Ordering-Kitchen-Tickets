package com.kce.restaurant.modal;

public class KitchenTicket {
    private static int ticketCount = 1;
    private int ticketId;
    private Order order;
    private String status;

    public KitchenTicket(Order order) {
        this.ticketId = ticketCount++;
        this.order = order;
        this.status = "Pending";
    }

    public int getTicketId() {
        return ticketId;
    }

    public Order getOrder() {
        return order;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String s) {
        this.status = s;
    }

    public String toString() {
        return "KitchenTicket ID: " + ticketId + ", Order ID: " + order.getOrderId() + ", Status: " + status;
    }
}