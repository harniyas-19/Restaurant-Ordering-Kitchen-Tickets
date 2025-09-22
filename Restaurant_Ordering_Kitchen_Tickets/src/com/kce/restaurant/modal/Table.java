package com.kce.restaurant.modal;

public class Table {
    private int tableNumber;
    private boolean occupied;

    public Table(int tableNumber) {
        this.tableNumber = tableNumber;
        this.occupied = false;
    }

    public int getTableNumber() {
        return tableNumber;
    }

    public boolean isOccupied() {
        return occupied;
    }

    public void assignTable() {
        occupied = true;
    }

    public void freeTable() {
        occupied = false;
    }

    public String toString() {
        return "Table " + tableNumber + " - " + (occupied ? "Occupied" : "Available");
    }
}
