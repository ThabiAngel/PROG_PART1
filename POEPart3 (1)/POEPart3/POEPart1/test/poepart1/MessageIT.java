/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package poepart1;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author E7240
 */
public class MessageIT {
    
    public MessageIT() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of checkMessageID method, of class Message.
     */
    @Test
    public void testCheckMessageID() {
        Message m = new Message("1234567890", 1, "+27712345678", "Hello world", Message.Action.SEND);
        assertTrue(m.checkMessageID(), "10-digit numeric ID should be valid");
    }

    /**
     * Test of checkRecipientCell method, of class Message.
     */
    @Test
    public void testCheckRecipientCell() {
        Message m = new Message("1234567890", 1, "+27712345678", "Test message", Message.Action.SEND);
        assertTrue(m.checkRecipientCell(), "Valid SA number +27######### should pass");
    }

    /**
     * Test of sendMessage method, of class Message.
     */
    @Test
    public void testSendMessage() {
        Message sendMsg = new Message("1234567890", 1, "+27712345678", "Hi", Message.Action.SEND);
        Message discardMsg = new Message("1234567891", 2, "+27712345679", "Hi", Message.Action.DISCARD);
        Message storeMsg = new Message("1234567892", 3, "+27712345670", "Hi", Message.Action.STORE);
        
        assertEquals("Message successfully sent.", sendMsg.sendMessage());
        assertEquals("Press 0 to delete message.", discardMsg.sendMessage());
        assertEquals("Message successfully stored.", storeMsg.sendMessage());
    }

    /**
     * Test of storeMessage method, of class Message.
     * We just assert that it does not throw an exception.
     */
    @Test
    public void testStoreMessage() {
        Message m = new Message("1234567890", 1, "+27712345678", "Stored message", Message.Action.STORE);
        assertDoesNotThrow(m::storeMessage, "Storing a message should not throw an exception");
    }

    /**
     * Test of printMessage method, of class Message.
     */
    @Test
    public void testPrintMessage() {
        Message m = new Message("1234567890", 1, "+27712345678", "Hello world", Message.Action.SEND);
        String printed = m.printMessage();
        assertTrue(printed.contains("MessageID: 1234567890"));
        assertTrue(printed.contains("Recipient: +27712345678"));
        assertTrue(printed.contains("Message: Hello world"));
    }

    /**
     * Test of generateId10 method, of class Message.
     */
    @Test
    public void testGenerateId10() {
        String id = Message.generateId10();
        assertEquals(10, id.length(), "Generated ID should be 10 characters long");
        assertTrue(id.matches("\\d{10}"), "Generated ID should contain only digits");
    }

    /**
     * Test of getTotalMessagesSent method, of class Message.
     */
    @Test
    public void testGetTotalMessagesSent() {
        int before = Message.getTotalMessagesSent();
        new Message("1234567890", 1, "+27712345678", "Msg 1", Message.Action.SEND);
        new Message("1234567891", 2, "+27712345679", "Msg 2", Message.Action.SEND);
        int after = Message.getTotalMessagesSent();
        assertEquals(before + 2, after, "TotalMessagesSent should increase by 2 after sending two messages");
    }

    /**
     * Test of validateBody method, of class Message.
     */
    @Test
    public void testValidateBody() {
        String shortBody = "Short message";
        String resultShort = Message.validateBody(shortBody);
        assertEquals("Message ready to send.", resultShort);

        // build body > 250 chars
        StringBuilder longBody = new StringBuilder();
        for (int i = 0; i < 260; i++) longBody.append("a");
        String resultLong = Message.validateBody(longBody.toString());
        assertTrue(resultLong.startsWith("Message exceeds 250 characters by"));
    }

    /**
     * Test of getMessageId method, of class Message.
     */
    @Test
    public void testGetMessageId() {
        Message m = new Message("1234567890", 1, "+27712345678", "Hi", Message.Action.SEND);
        assertEquals("1234567890", m.getMessageId());
    }

    /**
     * Test of getMessageNumber method, of class Message.
     */
    @Test
    public void testGetMessageNumber() {
        Message m = new Message("1234567890", 5, "+27712345678", "Hi", Message.Action.SEND);
        assertEquals(5, m.getMessageNumber());
    }

    /**
     * Test of getRecipient method, of class Message.
     */
    @Test
    public void testGetRecipient() {
        Message m = new Message("1234567890", 1, "+27712345678", "Hi", Message.Action.SEND);
        assertEquals("+27712345678", m.getRecipient());
    }

    /**
     * Test of getText method, of class Message.
     */
    @Test
    public void testGetText() {
        Message m = new Message("1234567890", 1, "+27712345678", "Hello there", Message.Action.SEND);
        assertEquals("Hello there", m.getText());
    }

    /**
     * Test of getMessageHash method, of class Message.
     */
    @Test
    public void testGetMessageHash() {
        Message m = new Message("1234567890", 1, "+27712345678", "Hello world", Message.Action.SEND);
        String hash = m.getMessageHash();
        assertNotNull(hash);
        assertFalse(hash.isEmpty());
        // Starts with first 2 digits, then colon, and message number
        assertTrue(hash.startsWith("12:1".toUpperCase()));
    }

    /**
     * Test of getAction method, of class Message.
     */
    @Test
    public void testGetAction() {
        Message m = new Message("1234567890", 1, "+27712345678", "Hello", Message.Action.STORE);
        assertEquals(Message.Action.STORE, m.getAction());
    }

    /**
     * Test of returnTotalMessages method, of class Message.
     */
    @Test
    public void testReturnTotalMessages() {
        int before = Message.returnTotalMessages();
        new Message("1234567899", 99, "+27712345678", "Another", Message.Action.SEND);
        int after = Message.returnTotalMessages();
        assertEquals(before + 1, after, "returnTotalMessages() should track total messages sent");
    }
}
