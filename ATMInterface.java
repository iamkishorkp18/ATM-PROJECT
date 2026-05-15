package com.atm;

import java.util.Scanner;

public class ATMInterface {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Default User Details
        UserAccount user = new UserAccount("Kishor", "12345", "1234", 50000.0);

        ATM atm = new ATM(user);

        System.out.println("=================================");
        System.out.println("        WELCOME TO JAVA ATM      ");
        System.out.println("=================================");

        System.out.print("Enter User ID: ");
        String userId = sc.nextLine();

        System.out.print("Enter PIN: ");
        String pin = sc.nextLine();

        if (atm.authenticate(userId, pin)) {
            System.out.println("\nLogin Successful!");
            atm.showMenu(sc);
        } else {
            System.out.println("\nInvalid User ID or PIN.");
        }

        sc.close();
    }
}
