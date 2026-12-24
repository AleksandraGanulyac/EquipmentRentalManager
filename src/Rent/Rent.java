package Rent;

import Customers.Customer;
import Customers.CustomerManager;
import Equipment.Equipment;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Rent {
    RentManager rentManager;
    private int id;
    private Customer customer;
    private List<Equipment> equipments;
    private LocalDate start;
    private int days;
    private double cost;
    private RentStatus status;

    Rent(Customer customer, List<Equipment> equipments, int days, double cost, RentManager rentManager){
        this.customer = customer;
        this.equipments = equipments;
        this.days = days;
        this.cost = cost;
        this.rentManager = rentManager;

        id = rentManager.getId();
        start = LocalDate.now();
        status = RentStatus.ACTIVE;
    }

    @Override
    public String toString(){
        return "ID: " + id + " Customer: " + customer + " Equipments: " + equipments + " Start: " + start + " Days: " + days +  " Cost: " + cost + " Status: " + status;
    }

    public void setStatus(RentStatus status) {
        this.status = status;
    }

    public List<Equipment> getEquipments() {
        return equipments;
    }

    public Customer getCustomer() {
        return customer;
    }
}

