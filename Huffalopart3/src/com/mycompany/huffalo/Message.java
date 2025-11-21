package com.mycompany.huffalo;

public class Message {
    private String recipient;
    private String messageText;
    private String flag;
    private String messageID;
    private String messageHash;

    public Message(String recipient, String messageText, String flag, String messageID, String messageHash) {
        this.recipient = recipient;
        this.messageText = messageText;
        this.flag = flag;
        this.messageID = messageID;
        this.messageHash = messageHash;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessageText() {
        return messageText;
    }

    public String getFlag() {
        return flag;
    }

    public String getMessageID() {
        return messageID;
    }

    public String getMessageHash() {
        return messageHash;
    }

    @Override
    public String toString() {
        return "Message{" +
                "Recipient='" + recipient + '\'' +
                ", Message='" + messageText + '\'' +
                ", Flag='" + flag + '\'' +
                ", ID='" + messageID + '\'' +
                ", Hash='" + messageHash + '\'' +
                '}';
    }
}
