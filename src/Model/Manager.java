package Model;

import Customers.Customer;
import Customers.CustomerManager;
import Equipment.Equipment;
import Equipment.EquipmentCategory;
import Equipment.EquipmentManager;
import Rent.RentManager;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Manager {

    Scanner scanner = new Scanner(System.in);
    CustomerManager customerManager = new CustomerManager();
    EquipmentManager equipmentManager = new EquipmentManager();
    RentManager rentManager = new RentManager();

    //1. Просмотр оборудования
    public void allEquipment(){
        equipmentManager.getAllEquipment();
    }

    //2. Добавить оборудование
    public void setEquipments(){
        //String title, EquipmentCategory category, double price
        EquipmentCategory category = EquipmentCategory.OTHER;
        String title = null;
        boolean titleValid = false;
        System.out.println("Enter the name of equipment: ");

        while(!titleValid){
            try {
                title = scanner.nextLine();
                titleValid = true;
            }
            catch (Exception e){
                System.out.println("Ошибка попробуйте снова");
            }
        }

        int choice = 0;
        boolean choiceValid = false;

        System.out.println("Enter the category: ");
        System.out.println("1 - Camera");
        System.out.println("2 - Laptop");
        System.out.println("3 - Microphone");
        System.out.println("4 - Lighting");
        System.out.println("5 - Other");
        System.out.println("Choose a number: ");

        while(!choiceValid){
            try {
                choice = Integer.parseInt(scanner.nextLine());
                choiceValid = true;
            }
            catch (Exception e){
                System.out.println("Ошибка попробуйте снова");
            }
        }

        switch (choice){
            case 1 -> category = EquipmentCategory.CAMERA;
            case 2 -> category = EquipmentCategory.LAPTOP;
            case 3 -> category = EquipmentCategory.MICROPHONE;
            case 4 -> category = EquipmentCategory.LIGHTING;
            case 5 -> category = EquipmentCategory.OTHER;
            default -> category = EquipmentCategory.OTHER;
        }

        double price= 0;
        boolean priceValid = false;


        System.out.println("Enter price: ");
        while(!priceValid){
            try {
                price = Double.parseDouble(scanner.nextLine());
                priceValid = true;
            }
            catch (Exception e){
                System.out.println("Ошибка попробуйте снова");
            }
        }

        equipmentManager.addEquipment(title, category, price);
    }

    //3. просмотр клиентов
    public void displayCustomers(){
        customerManager.getAllCustomers();
    }

    //4
    public void addCustomer(){
        //String name, int Phone
        String name = null;
        boolean nameValid = false;
        System.out.println("Enter name: ");
        while(!nameValid){
            try {
                name = scanner.nextLine();
                nameValid = true;
            }
            catch (Exception e){
                System.out.println("Ошибка попробуйте снова");
            }
        }
        int phone = 0;
        boolean phoneValid = false;
        System.out.println("Enter phone: ");
        while(!phoneValid){
            try {
                phone = Integer.parseInt(scanner.nextLine());
                phoneValid = true;
            }
            catch (Exception e){
                System.out.println("Ошибка попробуйте снова");
            }
        }

        customerManager.addCustomer(name, phone);
    }

    //5. Оформление аренды
    public void createRent(){
        customerManager.getAllCustomers();
        System.out.println("Выберите нужного пользователя: ");
        int id = 1;
        boolean idValid = false;
        while(!idValid){
            try {
                id = Integer.parseInt(scanner.nextLine());
                idValid = true;
            }
            catch (Exception e){
                System.out.println("Ошибка попробуйте снова");
            }
        }

        equipmentManager.getAvailableEquipment();
        System.out.println("Сколько оборудования вам надо: ");
        int number = 0;
        boolean numberValid = false;

        while (!numberValid){
            try {
                number = Integer.parseInt(scanner.nextLine());
                numberValid = true;
            }
            catch (Exception e){
                System.out.println("Ошибка попробуйте снова");
            }
        }
        List<Equipment> equipment = new ArrayList<>();
        for(int i = 1; i <= number; i++){
            int idEquipment = 0;
            boolean idEquipmentValid = false;
            System.out.println("Enter equipment id: ");
            while (!idEquipmentValid){
                try {
                    idEquipment = Integer.parseInt(scanner.nextLine());
                    idEquipmentValid = true;
                }
                catch (Exception e){
                    System.out.println("Ошибка попробуйте снова");
                }
            }

            equipment.add(i, equipmentManager.getEquipment(idEquipment));
        }

        System.out.println("На сколько дней берете: ");
        int days = 0;
        boolean daysValid = false;
        while (!daysValid){
            try {
                days = Integer.parseInt(scanner.nextLine());
                daysValid = true;
            }
            catch (Exception e){
                System.out.println("Ошибка попробуйте снова");
            }
        }

        double sum = costCalculation(equipment, days);
        rentManager.addRent(customerManager.getCustomer(id), equipment, days, sum);
        customerManager.addRent(id, rentManager.getRent(rentManager.getId() - 1));
    }

    //Расчет стоимости
    private double costCalculation(List<Equipment> equipment, int days){
        double sum = 0;
        for(Equipment equipment1 : equipment){
            sum += equipment1.getPrice() * days;
        }
        return sum;
    }

    //6. Просмотр всех аренд
    public void getAllRent(){
        rentManager.allRent();
    }

    //7. Поиск аренды по id
    public void getRent(){
        int id = 1;
        boolean valid = false;
        System.out.println("Enter rent ID: ");

        while (!valid){
            try {
                id = Integer.parseInt(scanner.nextLine());
                valid = true;
            }
            catch (Exception e){
                System.out.println("Ошибка попробуйте снова");
            }
        }

        System.out.println(rentManager.getRent(id));
    }

    //8. Завершение аренды
    public void stopRent(){
        rentManager.allActiveRent();
        System.out.println("Выберите номер который хотите завершить: ");
        int id = 1;
        boolean valid = false;
        while (!valid){
            try {
                id = Integer.parseInt(scanner.nextLine());
                valid = true;
            }
            catch (Exception e){
                System.out.println("Ошибка попробуйте снова");
            }
        }


        rentManager.stopRent(id);
        Customer customer = rentManager.getRent(id).getCustomer();
        customer.removeRent(id, rentManager.getRent(id));
    }

    //9. Отмена аренды
    public void cancelRent(){
        rentManager.allActiveRent();
        System.out.println("Выберите номер который хотите завершить: ");
        int id = 1;
        boolean valid = false;
        while (!valid){
            try {
                id = Integer.parseInt(scanner.nextLine());
                valid = true;
            }
            catch (Exception e){
                System.out.println("Ошибка попробуйте снова");
            }
        }

        rentManager.cancelation(id);
        Customer customer = rentManager.getRent(id).getCustomer();
        customer.removeRent(id, rentManager.getRent(id));
    }
}
