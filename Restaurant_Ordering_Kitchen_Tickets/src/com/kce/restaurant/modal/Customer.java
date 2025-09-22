package com.kce.restaurant.modal;

public class Customer {
    private String name;
    private Table table;

    public Customer(String name, Table table) {
        this.name = name;
        this.table = table;
        table.assignTable();
    }

    public String getName() {
        return name;
    }

    public Table getTable() {
        return table;
    }

    public String toString() {
        return "Customer: " + name + " at Table " + table.getTableNumber();
    }
}
