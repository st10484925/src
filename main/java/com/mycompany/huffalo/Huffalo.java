package com.mycompany.huffalo;

import java.util.ArrayList;
import java.util.Scanner;

public class Huffalo {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        ArrayList<Message> messages = new ArrayList<>(); 

        System.out.println("Welcome to QuickChat - Huffalo Edition!");

        
        boolean loggedIn = true;

        if (!loggedIn) {
            System.out.println("Please login first to send messages.");
            return;
        }

        System.out.print("Enter how many messages you would like to send: ");
        int numberOfMessages = input.nextInt();
        input.nextLine(); 

        
        for (int i = 0; i < numberOfMessages; i++) {
            System.out.println("\n--- Message " + (i + 1) + " ---");
            System.out.print("Enter recipient phone number: ");
            String recipient = input.nextLine();

            System.out.print("Enter your message: ");
            String text = input.nextLine();

            Message msg = new Message(text, recipient);
            msg.sendMessage();
            messages.add(msg);
        }

        
        int choice;
        do {
            System.out.println("\n========== HUFFALO MENU ==========");
            System.out.println("1) Send more messages");
            System.out.println("2) Show recently sent messages");
            System.out.println("3) Quit");
            System.out.print("Enter your choice: ");
            choice = input.nextInt();
            input.nextLine(); 
 
            switch (choice) {
                case 1:
                    System.out.print("Enter how many messages you would like to send: ");
                    int more = input.nextInt();
                    input.nextLine();
                    for (int i = 0; i < more; i++) {
                        System.out.println("\n--- Message " + (i + 1) + " ---");
                        System.out.print("Enter recipient phone number: ");
                        String recipient = input.nextLine();

                        System.out.print("Enter your message: ");
                        String text = input.nextLine();

                        Message msg = new Message(text, recipient);
                        msg.sendMessage();
                        messages.add(msg);
                    }
                    break;

                case 2:
                    if (messages.isEmpty()) {
                        System.out.println("No messages sent yet. (Coming Soon)");
                    } else {
                        System.out.println("\nRecently Sent Messages:");
                        for (Message msg : messages) {
                            System.out.println("--------------------------");
                            System.out.println(msg.getMessageDetails());
                        }
                    }
                    break;

                case 3:
                    System.out.println("Goodbye from Huffalo Chat!");
                    break;

                default:
                    System.out.println("Invalid choice, please try again.");
            }
        } while (choice != 3);

        input.close();
    }
}

