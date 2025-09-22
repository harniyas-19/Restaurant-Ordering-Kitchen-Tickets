package com.kce.restaurant.service;

import java.util.ArrayList;
import java.util.List;

import com.kce.restaurant.exception.TableNotAvailableException;
import com.kce.restaurant.modal.CardPayment;
import com.kce.restaurant.modal.CashPayment;
import com.kce.restaurant.modal.Customer;
import com.kce.restaurant.modal.MenuItem;
import com.kce.restaurant.modal.Order;
import com.kce.restaurant.modal.Payment;
import com.kce.restaurant.modal.Table;

public class RestaurantService {
    private ArrayList<Table> tables;
    private ArrayList<MenuItem> menu;
    private Customer currentCustomer;
    private Order currentOrder;

    public RestaurantService() {
        tables = new ArrayList<>();
        tables.add(new Table(1));
        tables.add(new Table(2));

        menu = new ArrayList<>();
        menu.add(new MenuItem("Pizza", 200));
        menu.add(new MenuItem("Burger", 120));
        menu.add(new MenuItem("Coke", 50));
    }

    public Customer addCustomer(String name, int tableNum) throws TableNotAvailableException {
        Table t = tables.get(tableNum - 1);
        if (t.isOccupied()) {
            throw new TableNotAvailableException("Table already occupied!");
        }
        currentCustomer = new Customer(name, t);
        return currentCustomer;
    }

    public void showMenu() {
        for (int i = 0; i < menu.size(); i++) {
            System.out.println((i + 1) + ". " + menu.get(i));
        }
    }

    public Order placeOrder(int itemNum) {
        if (currentCustomer == null) {
            System.out.println("No customer found!");
            return null;
        }
        if (currentOrder == null) {
            currentOrder = new Order(currentCustomer);
        }
        currentOrder.addItem(menu.get(itemNum - 1));
        return currentOrder;
    }

    public int generateBill(int paymentType) {
        if (currentOrder == null) {
            System.out.println("No order found!");
            return paymentType;
        }
        double total = currentOrder.getTotal();
        System.out.println("Bill Amount: Rs." + total);

        Payment p;
        if (paymentType == 1)
            p = new CashPayment(total);
        else
            p = new CardPayment(total);

        p.pay();

        currentCustomer.getTable().freeTable();
        currentCustomer = null;
        currentOrder = null;
		return paymentType;
	}

	public Order createOrder() {
		// TODO Auto-generated method stub
		return null;
	}

	public List<MenuItem> getMenu() {
		// TODO Auto-generated method stub
		return null;
	}

	public void addItemToOrder(int itemNum) {
		// TODO Auto-generated method stub
		
	}

	public void makePayment(int pm) {
		// TODO Auto-generated method stub
		
	}
}
