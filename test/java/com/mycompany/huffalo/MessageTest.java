package com.mycompany.huffalo;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MessageTest {

    private Message message;

    @BeforeEach
    public void setup() {
        
        message = new Message("Hello Huffalo!", "+27611456205");
    }

    @Test
    public void testSendMessage() {
        
        assertFalse(message.isSent());

        
        message.sendMessage();

        
        assertTrue(message.isSent());
    }

    @Test
    public void testMarkAsReceived() {
        
        message.markAsReceived();
        assertFalse(message.isReceived(), "Message cannot be received before sending");

        
        message.sendMessage();
        message.markAsReceived();
        assertTrue(message.isReceived(), "Message should be marked as received after sending");
    }

    @Test
    public void testMarkAsRead() {
       
        message.markAsRead();
        assertFalse(message.isRead(), "Message cannot be read before being received");

        
        message.sendMessage();
        message.markAsReceived();
        message.markAsRead();
        assertTrue(message.isRead(), "Message should be marked as read after being received");
    }

    @Test
    public void testMessageDetails() {
        message.sendMessage();
        message.markAsReceived();
        message.markAsRead();

        String details = message.getMessageDetails();

        assertTrue(details.contains("Hello Huffalo!"));
        assertTrue(details.contains("+27838968976"));
        assertTrue(details.contains("Sent: true"));
        assertTrue(details.contains("Received: true"));
        assertTrue(details.contains("Read: true"));
    }
}
