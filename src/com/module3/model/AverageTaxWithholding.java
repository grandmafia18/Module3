package com.module3.model;

import java.util.Scanner; // Import the Scanner class to read user input

public class AverageTaxWithholding {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in); // Create a Scanner object

        // Declare variables
        double weeklyIncome;
        double taxRate;
        double taxWithholding;

        // Prompt user for weekly income
        System.out.print("Enter your weekly income: $"); 
        weeklyIncome = input.nextDouble(); // Read the weekly income from user input

        // Determine tax rate based on income guidelines
        if (weeklyIncome < 500) {
            taxRate = 0.10; // 10% tax rate for incomes less than $500
        } else if (weeklyIncome >= 500 && weeklyIncome < 1500) {
            taxRate = 0.15; // 15% tax rate for incomes >= $500 and < $1500
        } else if (weeklyIncome >= 1500 && weeklyIncome < 2500) {
            taxRate = 0.20; // 20% tax rate for incomes >= $1500 and < $2500
        } else {
            taxRate = 0.30; // 30% tax rate for incomes >= $2500
        }

        // Calculate tax withholding
        taxWithholding = weeklyIncome * taxRate; 

        // Display the weekly average tax withholding
        System.out.println("Your weekly average tax withholding is: $" + String.format("%.2f", taxWithholding)); // Format output to two decimal places

        input.close(); // Close the Scanner to prevent resource leaks
    }
}
