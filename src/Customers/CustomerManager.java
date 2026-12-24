package Customers;

import Rent.Rent;

import java.util.HashMap;
import java.util.Map;

public class CustomerManager {
    private int ID = 1;
    private Map<Integer, Customer> customers = new HashMap<>();

     public void addCustomer(String name, int phone){
         customers.put(ID, new Customer(name, phone, this));
         ID++;
     }

    public int getID() {
        return ID;
    }

    public void getAllCustomers(){
         for(Map.Entry<Integer, Customer> customer : customers.entrySet()){
             System.out.println(customer.getValue());
         }
    }

    public Customer getCustomer(int id){
         return customers.get(id);
    }

    public void addRent(int id, Rent rent){
         customers.get(id).addRent(rent);
    }

}
