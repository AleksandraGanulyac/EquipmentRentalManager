package Customers;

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
}
