package Equipment;

import java.util.HashMap;
import java.util.Map;

public class EquipmentManager {

    private int ID = 1;
    private Map<Integer, Equipment> equipments = new HashMap();

    public int getID() {
        return ID;
    }

    public void addEquipment(String title, EquipmentCategory category, double price){
        equipments.put(ID, new Equipment(title, category, price, this));
        ID++;
    }

    public Equipment getEquipment(int id){
        if(!equipments.containsKey(id)){
            System.out.println("Such an ID does not exist.");
            return null;
        }
        for(Map.Entry<Integer, Equipment> enter : equipments.entrySet()){
            if(id == enter.getKey()){
                return enter.getValue();
            }
        }
        return null;
    }

    public void getAllEquipment() {
        if(equipments.isEmpty()){
            System.out.println("There are no equipments.");
            return;
        }

        for(Map.Entry<Integer, Equipment> enter : equipments.entrySet()){
            System.out.println(enter.getValue());
        }
    }

    public void getAvailableEquipment(){
        for(Map.Entry<Integer, Equipment> enter : equipments.entrySet()){
            if(enter.getValue().isAvailability()){
                System.out.println(enter.getValue());
            }
        }
    }
}
