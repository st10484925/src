package com.mycompany.huffalo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class HuffaloTest {

    private MessageHandler handler;

    @BeforeEach
    public void setUp() {
        handler = new MessageHandler();
        handler.populateTestData(); // Load initial sample data before each test
    }

    // ✅ Test 1: Ensure the sent messages list is populated correctly
    @Test
    public void testSentMessagesPopulated() {
        assertEquals(2, handler.getSentMessages().size(), 
            "Expected 2 sent messages after population.");
    }

    // ✅ Test 2: Check if the expected longest message exists in stored messages
    @Test
    public void testLongestMessageExists() {
        String expectedLongest = "Where are you? You are late! I have asked you to be on time.";
        boolean found = handler.getStoredMessages().stream()
                .anyMatch(m -> m.getMessageText().equals(expectedLongest));
        assertTrue(found, "The expected longest message was not found.");
    }

    // ✅ Test 3: Test searching by Message ID (ensures no errors or nulls)
    @Test
    public void testSearchByMessageID() {
        assertDoesNotThrow(() -> handler.searchByMessageID("MSG004"),
            "Searching by message ID should not throw an exception.");
    }

    // ✅ Test 4: Test searching by recipient
    @Test
    public void testSearchByRecipient() {
        assertDoesNotThrow(() -> handler.searchByRecipient("+27838884567"),
            "Searching by recipient should not throw an exception.");
    }

    // ✅ Test 5: Test deleting a message by its hash
    @Test
    public void testDeleteMessageByHash() {
        // Get hash of an existing message
        String hash = MessageHandler.generateHash("Did you get the cake?");
        int before = handler.getSentMessages().size();

        handler.deleteByHash(hash);
        int after = handler.getSentMessages().size();

        // Verify the message was deleted
        assertEquals(before - 1, after, "Message should be deleted successfully.");
    }
}

