package com.pluralsight;

import java.util.Scanner;

public class FullNameParser {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);

        System.out.println("Please enter your full name: ");
        String fullName = keyboard.nextLine().trim();

        String[] parts = fullName.split("\\s+");

        String firstName = "";
        String middleName = "(none)";
        String lastName = "";

        // Assigning based on how many parts entered such as First Last or First Middle Last.

        if (parts.length == 2) {
            firstName = parts[0];
            lastName = parts[1];
        } else if (parts.length == 3) {
            firstName = parts[0];
            middleName = parts[1];
            lastName = parts[2];
        } else  {
            System.out.println("Invalid name format. Please enter either 'first last' or 'first middle last'.");
            fullName = keyboard.nextLine();
        }
        //Printing Results
        System.out.println("First name: " + firstName);
        System.out.println("Middle name: " + middleName);
        System.out.println("Last name: " + lastName);




    }
}
