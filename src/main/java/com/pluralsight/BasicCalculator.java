package com.pluralsight;

import java.util.Scanner;

// Exercise 3
public class BasicCalculator {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner scanner = new Scanner(System.in);

        // Prompt for first number
        System.out.print("Enter first number: ");
        double firstNumber = scanner.nextDouble();

        // Prompt for second number
        System.out.print("Enter second number: ");
        double secondNumber = scanner.nextDouble();

        // Show possible operations
        System.out.println("Possible Calculations:");
        System.out.println("(A)dd");
        System.out.println("(S)ubtract");
        System.out.println("(M)ultiply");
        System.out.println("(D)ivide");

        // Prompt user for an operation (but we'll always multiply)
        System.out.print("Please select an option:");
        String option = scanner.next();

        // Perform multiplication regardless of option chosen
        double result;

        // Perform calculation based on option
        switch (option) {
            case "A":
                result = firstNumber + secondNumber;
                System.out.println(firstNumber + " + " + secondNumber + " = " + result);
                break;
            case "S":
                result = firstNumber - secondNumber;
                System.out.println(firstNumber + " - " + secondNumber + " = " + result);
                break;
            case "M":
                result = firstNumber * secondNumber;
                System.out.println(firstNumber + " * " + secondNumber + " = " + result);
                break;
            case "D":
                if (secondNumber != 0) {
                    result = firstNumber / secondNumber;
                    System.out.println(firstNumber + " / " + secondNumber + " = " + result);
                } else {
                    System.out.println("Error: Cannot divide by zero.");
                }
                break;
            default:
                System.out.println("Invalid option selected.");
        }

        // Close scanner
        scanner.close();
    }
}
