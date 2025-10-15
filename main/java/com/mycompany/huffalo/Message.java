
package com.mycompany.huffalo;

class Message {
   
    private String messageText;
    private boolean isSent;
    private boolean isReceived;
    private boolean isRead;
    private String recipientNumber;

   
    public Message(String messageText, String recipientNumber) {
        this.messageText = messageText;
        this.recipientNumber = recipientNumber;
        this.isSent = false;
        this.isReceived = false;
        this.isRead = false;
    }

    
    public void sendMessage() {
        this.isSent = true;
        System.out.println("Message sent to " + recipientNumber + ": " + messageText);
    }

    
    public void markAsReceived() {
        if (isSent) {
            this.isReceived = true;
            System.out.println("Message received by " + recipientNumber);
        } else {
            System.out.println("Cannot mark as received. Message not sent yet.");
        }
    }

    
    public void markAsRead() {
        if (isReceived) {
            this.isRead = true;
            System.out.println("Message read by " + recipientNumber);
        } else {
            System.out.println("Cannot mark as read. Message not received yet.");
        }
    }

    
    public String getMessageDetails() {
        return "Message: " + messageText +
               "\nRecipient: " + recipientNumber +
               "\nSent: " + isSent +
               "\nReceived: " + isReceived +
               "\nRead: " + isRead;
    }

    
    public boolean isSent() { return isSent; }
    public boolean isReceived() { return isReceived; }
    public boolean isRead() { return isRead; }
}


