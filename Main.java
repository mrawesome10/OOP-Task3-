package restaurant;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // ArrayList
        ArrayList<MenuItem> items = new ArrayList<>();

        try {

            System.out.println("==== Restaurant Menu System ====");

            // User Input
            System.out.print("Enter food name: ");
            String foodName = input.nextLine();

            System.out.print("Enter food price: ");
            double foodPrice = input.nextDouble();

            Food food = new Food(foodName, foodPrice, true);

            items.add(food);

            input.nextLine();

            System.out.print("Enter drink name: ");
            String drinkName = input.nextLine();

            System.out.print("Enter drink price: ");
            double drinkPrice = input.nextDouble();

            Drink drink = new Drink(drinkName, drinkPrice, true);

            items.add(drink);

            System.out.println("\n===== BILL =====");

            // Polymorphism
            for (MenuItem item : items) {
                System.out.println(
                        item.getName() +
                        " Total Price: " +
                        item.calculateTotalPrice()
                );
            }

        }
        // Exception Handling
        catch (Exception e) {
            System.out.println("Invalid input!");
        }

        input.close();
    }
}