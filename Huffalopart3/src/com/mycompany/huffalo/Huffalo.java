package com.mycompany.huffalo;

import java.util.Scanner;

public class Huffalo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        MessageHandler handler = new MessageHandler();
        handler.populateTestData();

        int choice;
        do {
            System.out.println("\nWelcome to QuickChat - Huffalo Edition!");
            System.out.println("1. Display Sent Messages");
            System.out.println("2. Display Longest Sent Message");
            System.out.println("3. Search by Message ID");
            System.out.println("4. Search by Recipient");
            System.out.println("5. Delete Message by Hash");
            System.out.println("6. Display Sent Message Report");
            System.out.println("0. Exit");
            System.out.print("Enter option: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1 -> handler.displaySentMessages();
                case 2 -> handler.displayLongestSentMessage();
                case 3 -> {
                    System.out.print("Enter Message ID: ");
                    String id = input.nextLine();
                    handler.searchByMessageID(id);
                }
                case 4 -> {
                    System.out.print("Enter Recipient: ");
                    String rec = input.nextLine();
                    handler.searchByRecipient(rec);
                }
                case 5 -> {
                    System.out.print("Enter Message Hash: ");
                    String hash = input.nextLine();
                    handler.deleteByHash(hash);
                }
                case 6 -> handler.displayReport();
                case 0 -> System.out.println("Goodbye!");
                default -> System.out.println("Invalid option.");
            }

        } while (choice != 0);
    }
}
