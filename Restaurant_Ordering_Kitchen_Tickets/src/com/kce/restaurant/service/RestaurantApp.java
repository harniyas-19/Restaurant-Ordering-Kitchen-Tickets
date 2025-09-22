package com.kce.restaurant.service;

import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.InputMismatchException;

import com.kce.restaurant.exception.TableNotAvailableException;
import com.kce.restaurant.modal.Customer;
import com.kce.restaurant.modal.Order;
import com.kce.restaurant.modal.MenuItem;

public class RestaurantApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        RestaurantService service = new RestaurantService(); // must exist in this package

        while (true) {
            System.out.println("\n--- Restaurant Menu ---");
            System.out.println("1. Add Customer");
            System.out.println("2. Show Menu and Place Order");
            System.out.println("3. Generate Bill");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            String line = sc.nextLine();
            int choice;
            try {
                choice = Integer.parseInt(line.trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number (1-4).");
                continue;
            }

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter Customer Name: ");
                        String name = sc.nextLine().trim();
                        if (name.isEmpty()) {
                            System.out.println("Name cannot be empty.");
                            break;
                        }
                        int tnum = -1;
                        while (true) {
                            System.out.print("Choose Table Number (1/2): ");
                            String tline = sc.nextLine().trim();
                            try {
                                tnum = Integer.parseInt(tline);
                                if (tnum == 1 || tnum == 2) break;
                                System.out.println("Invalid table number. Choose 1 or 2.");
                            } catch (NumberFormatException ex) {
                                System.out.println("Please enter 1 or 2.");
                            }
                        }
                        Customer c = service.addCustomer(name, tnum);
                        System.out.println("Customer added: " + c);
                        break;

                    case 2:
                        Order order = service.createOrder();
                        if (order == null) {
                            System.out.println("Add a customer first!");
                            break;
                        }
                        List<MenuItem> menu = service.getMenu();
                        if (menu == null || menu.isEmpty()) {
                            System.out.println("Menu is not available.");
                            break;
                        }
                        for (int i = 0; i < menu.size(); i++) {
                            System.out.println((i + 1) + ". " + menu.get(i));
                        }
                        int itemNum = -1;
                        while (true) {
                            System.out.print("Choose item number: ");
                            String itemLine = sc.nextLine().trim();
                            try {
                                itemNum = Integer.parseInt(itemLine);
                                if (itemNum >= 1 && itemNum <= menu.size()) break;
                                System.out.println("Please choose a number between 1 and " + menu.size());
                            } catch (NumberFormatException ex) {
                                System.out.println("Enter a valid number.");
                            }
                        }
                       
                        service.addItemToOrder(itemNum);
                        System.out.println("Item added!");
                        break;

                    case 3:
                        double total = service.generateBill(0);
                        if (total <= 0) {
                            System.out.println("No order found!");
                            break;
                        }
                        System.out.println("Bill Amount: Rs." + total);
                        int pm = -1;
                        while (true) {
                            System.out.print("Pay by (1) Cash (2) Card: ");
                            String pmLine = sc.nextLine().trim();
                            try {
                                pm = Integer.parseInt(pmLine);
                                if (pm == 1 || pm == 2) break;
                                System.out.println("Choose 1 or 2.");
                            } catch (NumberFormatException ex) {
                                System.out.println("Enter 1 or 2.");
                            }
                        }
                        service.makePayment(pm);
                        break;

                    case 4:
                        System.out.println("Exiting...");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice!");
                }
            } catch (TableNotAvailableException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Unexpected error: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }
}
