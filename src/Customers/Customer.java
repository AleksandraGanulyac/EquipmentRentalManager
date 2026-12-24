package Customers;

import Rent.Rent;

import java.util.ArrayList;
import java.util.List;

public class Customer {
    CustomerManager customerManager;
    private int ID;
    private String name;
    private int phone;
    private List<Rent> allRents = new ArrayList<>();
    private List<Rent> activeRent = new ArrayList<>();

    Customer(String name, int phone, CustomerManager customerManager){
        this.ID = customerManager.getID();
        this.name = name;
        this.phone = phone;
    }

    @Override
    public String toString(){
        return "ID: " + ID + " Name: " + name + " Phone: " + phone;
    }

    public void addRent(Rent rent){
        allRents.add(rent);
        activeRent.add(rent);
    }

    public void removeRent(int index, Rent rent){
        allRents.set(index, rent);
        activeRent.remove(index);
    }

    public int getID() {
        return ID;
    }
}
