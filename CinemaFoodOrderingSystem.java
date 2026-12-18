package cinemafoodordering;

import java.util.ArrayList;
import java.util.Scanner;

class Food {
    int id;
    String name;
    double price;
   //constructor
    Food(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }
}

public class CinemaFoodOrderingSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Food> foodList = new ArrayList<>();

        foodList.add(new Food(1, "Popcorn", 150));
        foodList.add(new Food(2, "Burger", 120));
        foodList.add(new Food(3, "Pizza", 200));
        foodList.add(new Food(4, "Cold Drink", 80));
        foodList.add(new Food(5, "Sandwich", 100));

        double total = 0;

        System.out.println("================================");
        System.out.println("   CINEMA FOOD ORDERING SYSTEM");
        System.out.println("================================");

        System.out.print("Enter Customer Name: ");
        String customerName = sc.nextLine();

        int choice;

        do {

            System.out.println("\n--------- FOOD MENU ---------");

            for (Food food : foodList) {
                System.out.println(
                    food.id + ". " + food.name +
                    " - Rs." + food.price
                );
            }

            System.out.println("0. Generate Bill");

            System.out.print("Enter Food ID: ");

            try {
                choice = sc.nextInt();

                if (choice == 0) {
                    break;
                }

                Food selectedFood = null;

                for (Food food : foodList) {
                    if (food.id == choice) {
                        selectedFood = food;
                        break;
                    }
                }

                if (selectedFood == null) {
                    System.out.println("Invalid Food ID!");
                    continue;
                }

                System.out.print("Enter Quantity: ");
                int quantity = sc.nextInt();

                if (quantity <= 0) {
                    System.out.println("Quantity must be greater than 0!");
                    continue;
                }

                double amount = selectedFood.price * quantity;

                total = total + amount;

                System.out.println("Item Added Successfully!");
                System.out.println("Amount: Rs." + amount);

            } catch (Exception e) {
                System.out.println("Invalid Input! Please enter numbers.");
                sc.nextLine();
                choice = -1;
            }

        } while (choice != 0);

        double discount = 0;

        if (total >= 500) {
            discount = total * 0.10;
        }

        double finalAmount = total - discount;

        System.out.println("\n================================");
        System.out.println("          FINAL BILL");
        System.out.println("================================");

        System.out.println("Customer Name: " + customerName);
        System.out.println("Total Amount: Rs." + total);
        System.out.println("Discount: Rs." + discount);
        System.out.println("Final Amount: Rs." + finalAmount);

        System.out.println("================================");
        System.out.println("Thank You! Enjoy Your Movie!");
        System.out.println("================================");

        sc.close();
    }
}


