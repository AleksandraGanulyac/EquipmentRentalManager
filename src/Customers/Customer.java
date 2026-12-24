package Customers;

public class Customer {
    CustomerManager customerManager;
    private int ID;
    private String name;
    private int phone;

    Customer(String name, int phone, CustomerManager customerManager){
        this.ID = customerManager.getID();
        this.name = name;
        this.phone = phone;
    }

    @Override
    public String toString(){
        return "ID: " + ID + " Name: " + name + " Phone: " + phone;
    }
}
