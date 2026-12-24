package Equipment;

public class Equipment {
    private int ID;
    EquipmentManager equipmentManager;
    private String title;
    private EquipmentCategory category;
    private double price; // в день
    private boolean availability;

    Equipment(String title, EquipmentCategory category, double price, EquipmentManager equipmentManager){
        this.ID = equipmentManager.getID();
        this.title = title;
        this.category = category;
        this.price = price;
        this.equipmentManager = equipmentManager;

        this.availability = true;
    }

    public String getTitle() {
        return title;
    }

    public EquipmentCategory getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public boolean isAvailability() {
        return availability;
    }

    public void setAvailability(boolean availability) {
        this.availability = availability;
    }

    @Override
    public String toString(){
        return " ID: " + ID + " Name: " + title + " Category: " + category + " Price: " + price + " Availability: " + availability;
    }


}
