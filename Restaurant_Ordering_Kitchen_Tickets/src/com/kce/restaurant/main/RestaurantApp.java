package com.kce.restaurant.main;

import java.util.ArrayList;
import java.util.Scanner;

import com.kce.restaurant.modal.Bill;
import com.kce.restaurant.modal.CardPayment;
import com.kce.restaurant.modal.CashPayment;
import com.kce.restaurant.modal.Customer;
import com.kce.restaurant.modal.MenuItem;
import com.kce.restaurant.modal.Order;
import com.kce.restaurant.modal.Payment;
import com.kce.restaurant.modal.Table;

public class RestaurantApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Tables
        Table t1 = new Table(1);
        Table t2 = new Table(2);

        // Menu
        ArrayList<MenuItem> menu = new ArrayList<>();
        menu.add(new MenuItem("Pizza", 200));
        menu.add(new MenuItem("Burger", 120));
        menu.add(new MenuItem("Coke", 50));

        Customer customer = null;
        Order order = null;
        Bill bill = null;

        int choice;
        do {
            System.out.println("\n--- Restaurant Menu ---");
            System.out.println("1. Add Customer");
            System.out.println("2. Place Order");
            System.out.println("3. Generate Bill and Pay");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Customer Name: ");
                    sc.nextLine();
                    String name = sc.nextLine();
                    System.out.print("Choose Table (1 or 2): ");
                    int tnum = sc.nextInt();
                    Table table = (tnum == 1) ? t1 : t2;
                    if (table.isOccupied()) {
                        System.out.println("Table occupied! Choose another.");
                        break;
                    }
                    customer = new Customer(name, table);
                    System.out.println("Customer added: " + customer);
                    break;

                case 2:
                    if (customer == null) {
                        System.out.println("Add customer first!");
                        break;
                    }
                    order = new Order(customer);
                    System.out.println("Menu:");
                    for (int i = 0; i < menu.size(); i++) {
                        System.out.println((i + 1) + ". " + menu.get(i));
                    }
                    System.out.print("Enter item number: ");
                    int itemNum = sc.nextInt();
                    order.addItem(menu.get(itemNum - 1));
                    System.out.println("Order placed: " + order);
                    break;

                case 3:
                    if (order == null) {
                        System.out.println("Place order first!");
                        break;
                    }
                    bill = new Bill(order);
                    System.out.println("Bill Generated: " + bill);
                    System.out.println("Pay by (1) Cash (2) Card: ");
                    int pmode = sc.nextInt();
                    Payment p = (pmode == 1) ? new CashPayment(bill.getTotalAmount()) : new CardPayment(bill.getTotalAmount());
                    p.pay();
                    customer.getTable().freeTable();
                    break;

                case 4:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}
