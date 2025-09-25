package com.pluralsight;

public class VariableApp {
    public static void main(String[] args) {
        String favColor = "yellow";
        System.out.println("Favourite color is: " + favColor);
        int yearStarted = 2025;
        System.out.println("Year started: " + yearStarted);
        char middleInitial = 'A';
        System.out.println("Middle initial: " + middleInitial);
        boolean hasPets = true;
        System.out.println("Has pets? " + hasPets);
        String message = "Hello World!";
        System.out.println("Message: " + message);
        int daysInWeek = 7;
        System.out.println("Days in week: " + daysInWeek);
        double coffeePrice = 4.99;
        System.out.println("Coffee price: " + coffeePrice);
        char favoriteLetter = 'X';
        System.out.println("Favorite letter: " + favoriteLetter);
        boolean isRaining = true;
        System.out.println("Is raining? " + isRaining);

        // Print all values in complete sentences
        System.out.println("There are " + daysInWeek + " days in a week.");
        System.out.println("The price of coffee is $" + coffeePrice + ".");
        System.out.println("My favorite letter is " + favoriteLetter + ".");
        System.out.println("Is it raining? " + isRaining + ".");
    }
}
