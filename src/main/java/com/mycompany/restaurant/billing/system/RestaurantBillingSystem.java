package com.mycompany.restaurant.billing.system;

import java.util.Scanner;

public class RestaurantBillingSystem {

    public static void main(String[] args) {

        
        BillingService.loadSampleMenu();
        Scanner sc = BillingService.sc;

        while (true) {
            System.out.println("\n1. Add Menu Item");
            System.out.println("2. Remove Menu Item");
            System.out.println("3. Show Menu");
            System.out.println("4. Add to Cart");
            System.out.println("5. Generate Bill");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> BillingService.addMenuItem();
                case 2 -> BillingService.removeMenuItem();
                case 3 -> BillingService.showMenu();
                case 4 -> BillingService.addToCart();
                case 5 -> BillingService.generateBill();
                case 6 -> {
                    System.out.println("Thank you!");
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }
}
