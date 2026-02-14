package com.mycompany.restaurant.billing.system;

import java.util.*;

public class BillingService {

    static Scanner sc = new Scanner(System.in);
    static List<MenuItem> menu = new ArrayList<>();
    static Map<MenuItem, Integer> cart = new LinkedHashMap<>();
    static final double GST = 0.13;

    
    public static void loadSampleMenu() {
        menu.add(new MenuItem(1, "Momo (Steamed)", 150));
        menu.add(new MenuItem(2, "Momo (Fried)", 180));
        menu.add(new MenuItem(3, "Dal Bhat Tarkari", 200));
        menu.add(new MenuItem(4, "Chowmein", 180));
        menu.add(new MenuItem(5, "Sel Roti", 50));
        menu.add(new MenuItem(6, "Thukpa", 150));
        menu.add(new MenuItem(7, "Chatamari", 120));
        menu.add(new MenuItem(8, "Pani Puri", 100));
        menu.add(new MenuItem(9, "Aloo Tama", 160));
        menu.add(new MenuItem(10, "Samosa", 80));
    }

    
    public static void addMenuItem() {
        System.out.print("Enter item id: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter item name: ");
        String name = sc.nextLine();

        System.out.print("Enter price: ");
        double price = sc.nextDouble();

        menu.add(new MenuItem(id, name, price));
        System.out.println("Item added successfully!");
    }

    
    public static void removeMenuItem() {
        showMenu();
        System.out.print("Enter item id to remove: ");
        int id = sc.nextInt();

        boolean removed = menu.removeIf(item -> item.getId() == id);
        if (removed) {
            System.out.println("Item removed successfully!");
        } else {
            System.out.println("Item not found!");
        }
    }

    
    public static void showMenu() {
        System.out.println("\n--- MENU ---");
        if (menu.isEmpty()) {
            System.out.println("Menu is empty.");
        } else {
            for (MenuItem item : menu) {
                System.out.println(item.getId() + ". " + item.getName() + " - Rs " + item.getPrice());
            }
        }
    }

    
    public static void addToCart() {
        if (menu.isEmpty()) {
            System.out.println("Menu is empty. Add items first!");
            return;
        }

        showMenu();
        System.out.print("Enter item id to order: ");
        int id = sc.nextInt();

        System.out.print("Enter quantity: ");
        int qty = sc.nextInt();

        for (MenuItem item : menu) {
            if (item.getId() == id) {
                cart.put(item, cart.getOrDefault(item, 0) + qty);
                System.out.println("Added to cart!");
                return;
            }
        }
        System.out.println("Invalid item id!");
    }

    
    public static void generateBill() {
        if (cart.isEmpty()) {
            System.out.println("Cart is empty.");
            return;
        }

        double subtotal = 0;
        System.out.println("\n--- ITEMIZED BILL ---");
        System.out.printf("%-20s %-10s %-10s %-10s\n", "Item", "Price", "Qty", "Total");

        for (Map.Entry<MenuItem, Integer> entry : cart.entrySet()) {
            double total = entry.getKey().getPrice() * entry.getValue();
            subtotal += total;
            System.out.printf("%-20s Rs%-9.2f %-10d Rs%-9.2f\n",
                    entry.getKey().getName(), entry.getKey().getPrice(), entry.getValue(), total);
        }

        double gstAmount = subtotal * GST;
        System.out.println("------------------------------------------");
        System.out.printf("Subtotal: Rs %.2f\n", subtotal);
        System.out.printf("GST (13%%): Rs %.2f\n", gstAmount);
        System.out.printf("Total Bill: Rs %.2f\n", subtotal + gstAmount);
    }
}
