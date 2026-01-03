package org.example;

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        double currentBalance = 0.0;

        while (true) {
            System.out.println("Welcome to the Console ATM... ");
            System.out.println("Please select an option:");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Funds");
            System.out.println("3. Withdraw Funds");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            
            int choice = in.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Your Current Balance: " + currentBalance + " BDT\n\n");
                    break;

                case 2:
                    System.out.print("Enter deposit amount: ");
                    double deposit = in.nextDouble();

                    if (deposit <= 0) {
                        System.out.println("Invalid amount! Deposit must be positive(>0).\n\n");
                    } else {
                        currentBalance += deposit;
                        System.out.println("Deposit successful! New Balance: " + currentBalance + " BDT\n\n");
                    }
                    break;

                case 3:
                    System.out.print("Enter withdrawal amount: ");
                    double withdraw = in.nextDouble();

                    if (withdraw <= 0) {
                        System.out.println("Invalid amount! Withdrawal must be positive.\n\n");
                    }
                    else if (withdraw > currentBalance) {
                        System.out.println("Insufficient balance!\n\n");
                    } 
                    else {
                        currentBalance -= withdraw;
                        System.out.println("Withdrawal successful! Remaining Balance: " + currentBalance + " BDT\n\n");
                    }
                    break;

                case 4:
                    System.out.println("Thank you for using the ATM! Goodbye\n");
                    in.close();
                    return;

                default:
                    System.out.println("Invalid option! Please select 1 to 4 only.");
            }
        }
    }
}