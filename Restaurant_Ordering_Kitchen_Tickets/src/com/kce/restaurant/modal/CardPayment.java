package com.kce.restaurant.modal;

public class CardPayment extends Payment {

    public CardPayment(double amount) {
        super(amount);
    }

    public void pay() {
        System.out.println("Paid Rs." + amount + " using Card.");
    }
}
