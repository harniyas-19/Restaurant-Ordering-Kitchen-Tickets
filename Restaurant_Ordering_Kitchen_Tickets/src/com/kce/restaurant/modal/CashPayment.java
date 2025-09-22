package com.kce.restaurant.modal;

public class CashPayment extends Payment {

    public CashPayment(double amount) {
        super(amount);
    }

    public void pay() {
        System.out.println("Paid Rs." + amount + " in Cash.");
    }
}
