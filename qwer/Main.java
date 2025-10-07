package qwer;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Ввод данных с клавиатуры для холодильника
        System.out.println("Введите данные для холодильника:");
        System.out.print("Бренд: ");
        String fridgeBrand = scanner.nextLine();
        System.out.print("Вес (кг): ");
        double fridgeWeight = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Цвет: ");
        String fridgeColor = scanner.nextLine();
        System.out.print("Есть морозильная камера (true/false): ");
        boolean hasFreezer = scanner.nextBoolean();
        //вывод значений
        Fridge fridge_1 = new Fridge(fridgeBrand, fridgeWeight, fridgeColor, hasFreezer);

        fridge_1.coolDown();
        fridge_1.defrost();
        fridge_1.showInfo();

        System.out.println("\nВторой объект");
        Dishwasher dishwasher_sumsung = new Dishwasher("sumsung", 10, false, 54100);

         //Методы в классе посудомоечная машина
        dishwasher_sumsung.showInfo();
        dishwasher_sumsung.startWash();
        dishwasher_sumsung.showInfo();
        dishwasher_sumsung.finishWash();

        System.out.println("Третий объект");
        VacuumCleaner vacuumcleaner = new VacuumCleaner("dyson", 12, "black", 65 );

        // Методы в классе пылесос
        vacuumcleaner.showInfo();
        vacuumcleaner.proverkaPower();
        vacuumcleaner.zapuskVcl();


        System.out.println("\nВсего создано объектов: " + Appliances.getObjectCount());

        scanner.close();
    }
}

