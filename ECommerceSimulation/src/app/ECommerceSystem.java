package app;

import models.*;

import java.util.List;

public class ECommerceSystem {
    public static void main(String[] args) {
        Product phone = new Electronics("P001", "Smartphone", 2500.0, 24);
        Product tshirt = new Clothing("C001", "T-Shirt", 100.0, "M");

        User regularUser = new RegularUser("alice");
        User premiumUser = new PremiumUser("bob","Gold");

        regularUser.addProductToCart(phone);
        regularUser.addProductToCart(tshirt);

        premiumUser.addProductToCart(phone);
        premiumUser.addProductToCart(tshirt);

        System.out.println("=== Regular User Cart ===");
        printCart(regularUser);

        System.out.println("\n=== Premium User Cart ===");
        printCart(premiumUser);
    }

    private static void printCart(User user) {
        if (user instanceof PremiumUser) {
            PremiumUser premium = (PremiumUser) user;
            System.out.println("User: " + premium.getUsername() +
                    " (Membership Level: " + premium.getMembershipLevel() + ")");
        } else {
            System.out.println("User: " + user.getUsername());
        }

        List<Product> cart = user.getCartContents();
        for (Product p : cart) {
            System.out.println("- " + p.getName() + " | Price: " + p.getPrice()
                    + " | " + p.getDescription());
        }
    }
}