package com.pluralsight;

import java.util.Scanner;

public class PayrollCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String employeeName = scanner.nextLine();

        System.out.print("Enter hours worked: ");
        double hoursWorked = scanner.nextDouble();

        System.out.print("Enter your pay rate");
        double payRate = scanner.nextDouble();

        double grossPay = hoursWorked * payRate;

        System.out.println("\nPayroll Summary:");
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Gross Pay: $" + grossPay);

        scanner.close();
    }
}
