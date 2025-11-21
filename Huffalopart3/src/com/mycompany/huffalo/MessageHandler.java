package com.mycompany.huffalo;

import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Type;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;


public class MessageHandler {

    ArrayList<Message> sentMessages = new ArrayList<>();
    private ArrayList<Message> disregardedMessages = new ArrayList<>();
    private ArrayList<Message> storedMessages = new ArrayList<>();
    private ArrayList<String> messageHashes = new ArrayList<>();
    private ArrayList<String> messageIDs = new ArrayList<>();


    // ✅ Generate a hash for message text
    public static String generateHash(String messageText) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = digest.digest(messageText.getBytes());
            StringBuilder hex = new StringBuilder();
            for (byte b : hashBytes) {
                hex.append(String.format("%02x", b));
            }
            return hex.toString();
        } catch (NoSuchAlgorithmException e) {
            return "HashError";
        }
    }

    // ✅ Populate test data
    public void populateTestData() {
        addMessage(new Message("+27834557896", "Did you get the cake?", "Sent", "MSG001", generateHash("Did you get the cake?")));
        addMessage(new Message("+27838884567", "Where are you? You are late! I have asked you to be on time.", "Stored", "MSG002", generateHash("Where are you? You are late! I have asked you to be on time.")));
        addMessage(new Message("+27834484567", "Yohoooo, I am at your gate.", "Disregard", "MSG003", generateHash("Yohoooo, I am at your gate.")));
        addMessage(new Message("0838884567", "It is dinner time!", "Sent", "MSG004", generateHash("It is dinner time!")));
        addMessage(new Message("+27838884567", "Ok, I am leaving without you.", "Stored", "MSG005", generateHash("Ok, I am leaving without you.")));
    }

    // ✅ Add message to the correct list
    public void addMessage(Message msg) {
        switch (msg.getFlag().toLowerCase()) {
            case "sent" -> sentMessages.add(msg);
            case "stored" -> storedMessages.add(msg);
            case "disregard" -> disregardedMessages.add(msg);
            default -> System.out.println("⚠️ Unknown flag for message: " + msg.getMessageText());
        }
        messageHashes.add(msg.getMessageHash());
        messageIDs.add(msg.getMessageID());
    }

    // ✅ Read stored messages from JSON file
    public void readStoredMessagesFromJson(String filePath) {
        try (FileReader reader = new FileReader(filePath)) {
            Gson gson = new Gson();
            Type messageListType = null;
            
            ArrayList<Message> loadedMessages = gson.fromJson(reader, messageListType);

            if (loadedMessages != null) {
                storedMessages.addAll(loadedMessages);
            }

            System.out.println("✅ Stored messages loaded from JSON.");
        } catch (IOException e) {
            System.out.println("⚠️ Error reading JSON file: " + e.getMessage());
        }
    }
        
public ArrayList<Message> getSentMessages() 
{
    return sentMessages;
}

public ArrayList<Message> getStoredMessages() {
    return storedMessages;
}

public ArrayList<Message> getDisregardedMessages() {
    return disregardedMessages;
}
    // ✅ Display all sent message recipients
    public void displaySentMessages() {
        if (sentMessages.isEmpty()) {
            System.out.println("⚠️ No sent messages found.");
            return;
        }

        for (Message msg : sentMessages) {
            System.out.println("Sender: Developer | Recipient: " + msg.getRecipient());
        }
    }

    // ✅ Display the longest sent message
    public void displayLongestSentMessage() {
        if (sentMessages.isEmpty()) {
            System.out.println("⚠️ No sent messages available.");
            return;
        }

        Message longest = sentMessages.get(0);
        for (Message msg : sentMessages) {
            if (msg.getMessageText().length() > longest.getMessageText().length()) {
                longest = msg;
            }
        }

        System.out.println("Longest Sent Message: " + longest.getMessageText());
    }

    // ✅ Search for message by ID
    public void searchByMessageID(String messageID) {
        for (Message msg : sentMessages) {
            if (msg.getMessageID().equalsIgnoreCase(messageID)) {
                System.out.println("Recipient: " + msg.getRecipient());
                System.out.println("Message: " + msg.getMessageText());
                return;
            }
        }
        System.out.println("No message found for ID: " + messageID);
    }

    // ✅ Search messages sent or stored to a recipient
    public void searchByRecipient(String recipient) {
        boolean found = false;

        for (Message msg : sentMessages) {
            if (msg.getRecipient().equals(recipient)) {
                System.out.println("Sent: " + msg.getMessageText());
                found = true;
            }
        }

        for (Message msg : storedMessages) {
            if (msg.getRecipient().equals(recipient)) {
                System.out.println("Stored: " + msg.getMessageText());
                found = true;
            }
        }

        if (!found) {
            System.out.println("No messages found for recipient: " + recipient);
        }
    }

    // ✅ Delete message by hash safely
    public void deleteByHash(String hash) {
        Message toDelete = null;

        for (Message msg : sentMessages) {
            if (msg.getMessageHash().equals(hash)) {
                toDelete = msg;
                break;
            }
        }

        if (toDelete != null) {
            sentMessages.remove(toDelete);
            System.out.println("Message \"" + toDelete.getMessageText() + "\" successfully deleted.");
        } else {
            System.out.println("No message found with the given hash.");
        }
    }

    // ✅ Display a simple report
    public void displayReport() {
        System.out.println("====== SENT MESSAGES REPORT ======");
        for (Message msg : sentMessages) {
            System.out.println("Hash: " + msg.getMessageHash());
            System.out.println("Recipient: " + msg.getRecipient());
            System.out.println("Message: " + msg.getMessageText());
            System.out.println("----------------------------");
        }

        System.out.println("Total Sent: " + sentMessages.size());
        System.out.println("Total Stored: " + storedMessages.size());
        System.out.println("Total Disregarded: " + disregardedMessages.size());


}


}



