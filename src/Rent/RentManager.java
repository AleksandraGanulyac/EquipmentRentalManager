package Rent;

import Customers.Customer;
import Equipment.Equipment;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RentManager {
    private int id = 1;

    private Map<Integer, Rent> allRents = new HashMap<>();
    private Map<Integer, Rent> activeRents = new HashMap<>();
    public int getId() {
        return id;
    }

    public void addRent(Customer customer, List<Equipment> equipments, int days, double cost){
        Rent rent = new Rent(customer, equipments, days, cost, this);
        allRents.put(id, rent);
        activeRents.put(id, rent);

        for(Equipment equipment : equipments){
            if(!equipment.isAvailability()) {
                System.out.println("out of stock");
                allRents.get(id).setStatus(RentStatus.CANCELLED);
                activeRents.remove(id);
                return;
            }
        }
        for(Equipment equipment : equipments){
            equipment.setAvailability(false);
        }
        id++;
    }

    public Rent getRent(int id) {
        if (!allRents.containsKey(id)) {
            System.out.println("ID not found");
            return null;
        }
        return allRents.get(id);
    }

    public void allRent(){
        if(allRents.isEmpty()){
            System.out.println("There are no rentals.");
            return;
        }

        for(Map.Entry<Integer, Rent> rent : allRents.entrySet()){
            System.out.println(rent.getValue());
        }
    }

    public void allActiveRent(){
        for(Map.Entry<Integer, Rent> active : activeRents.entrySet()){
            System.out.println(active.getValue());
        }
    }

    public void stopRent(int id){
        allRents.get(id).setStatus(RentStatus.COMPLETED);
        List<Equipment> equipment = activeRents.get(id).getEquipments();
        activeRents.remove(id);

        for(Equipment equipment1 : equipment){
            equipment1.setAvailability(true);
        }
    }

    public void cancelation(int id){
        allRents.get(id).setStatus(RentStatus.CANCELLED);
        List<Equipment> equipment = activeRents.get(id).getEquipments();
        activeRents.remove(id);

        for(Equipment equipment1 : equipment){
            equipment1.setAvailability(true);
        }
    }

}
