import Model.Manager;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        Manager manager = new Manager();
        int choice = 0;
        boolean work = true;

        while (work){
            System.out.println("Menu");
            System.out.println("1. Просмотр оборудования");
            System.out.println("2. Добавление оборудования");
            System.out.println("3. Просмотр клиентов");
            System.out.println("4. Добавление клиента");
            System.out.println("5. Оформление аренды");
            System.out.println("6. Просмотр всех аренд");
            System.out.println("7. Поиск аренды по ID");
            System.out.println("8. Завершение аренды");
            System.out.println("9. Отмена аренды");
            System.out.println("0. Выход");
            System.out.println("Выберите цифру: ");

            boolean choiceValid = false;

            while (!choiceValid){
                try {
                    choice = Integer.parseInt(scanner.nextLine());
                    choiceValid = true;
                }
                catch (Exception e){
                    System.out.println("Ошибка попробуйте снова");
                }
            }

            switch (choice){
                case 1 -> manager.allEquipment();
                case 2 -> manager.setEquipments();
                case 3 -> manager.displayCustomers();
                case 4 -> manager.addCustomer();
                case 5 -> manager.createRent();
                case 6 -> manager.getAllRent();
                case 7 -> manager.getRent();
                case 8 -> manager.stopRent();
                case 9 -> manager.cancelRent();
                case 0 -> work = false;

            }
        }
    }
}
