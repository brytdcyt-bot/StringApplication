package com.pluralsight;

public class Reciept {
    public static void main(String[] args) {
        // 1. Item name and price
        String itemName = "apple";
        double itemPrice = 2.37;

        // 2. Quantity
        int quantity = 3;

        // Calculate total price
        double totalPrice = itemPrice * quantity;

        // 3. Build and print the receipt message
        System.out.println("You bought" + " " + quantity + " " + itemName +"(s) for $" + totalPrice);
    }
}