/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package poepart1;

import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;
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
public class MessageArraysIT {
    
    public MessageArraysIT() {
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

    private List<Message> buildSampleHistory() {
        List<Message> history = new ArrayList<>();
        history.add(new Message("1111111111", 1, "+27710000001", "Short", Message.Action.SEND));
        history.add(new Message("2222222222", 2, "+27710000002",
                "This is a much longer message body", Message.Action.SEND));
        history.add(new Message("3333333333", 3, "+27710000001", "Stored one", Message.Action.STORE));
        return history;
    }

    /**
     * Test of displaySenderAndRecipients method, of class MessageArrays.
     */
    @Test
    public void testDisplaySenderAndRecipients() {
        List<Message> history = buildSampleHistory();
        MessageArrays instance = new MessageArrays(history);
        String result = instance.displaySenderAndRecipients("Test Sender");
        assertTrue(result.contains("Sender: Test Sender"));
        assertTrue(result.contains("+27710000001"));
        assertTrue(result.contains("+27710000002"));
    }

    /**
     * Test of getLongestSentMessage method, of class MessageArrays.
     */
    @Test
    public void testGetLongestSentMessage() {
        List<Message> history = buildSampleHistory();
        MessageArrays instance = new MessageArrays(history);
        String longest = instance.getLongestSentMessage();
        assertEquals("This is a much longer message body", longest);
    }

    /**
     * Test of searchByMessageId method, of class MessageArrays.
     */
    @Test
    public void testSearchByMessageId() {
        List<Message> history = buildSampleHistory();
        MessageArrays instance = new MessageArrays(history);
        String result = instance.searchByMessageId("1111111111");
        assertTrue(result.contains("Recipient: +27710000001"));
        assertTrue(result.contains("Short"));
    }

    /**
     * Test of searchMessagesForRecipient method, of class MessageArrays.
     */
    @Test
    public void testSearchMessagesForRecipient() {
        List<Message> history = buildSampleHistory();
        MessageArrays instance = new MessageArrays(history);
        String result = instance.searchMessagesForRecipient("+27710000001");
        assertTrue(result.contains("MessageID: 1111111111"));
        // Only sent messages to that recipient should be included
        assertTrue(result.contains("Short"));
    }

    /**
     * Test of deleteByMessageHash method, of class MessageArrays.
     */
    @Test
    public void testDeleteByMessageHash() {
        List<Message> history = buildSampleHistory();
        MessageArrays instance = new MessageArrays(history);

        // pick hash of first message
        String hashToDelete = history.get(0).getMessageHash();
        boolean deleted = instance.deleteByMessageHash(hashToDelete);
        assertTrue(deleted, "Existing hash should be deletable");

        // trying again should return false
        boolean deletedAgain = instance.deleteByMessageHash(hashToDelete);
        assertFalse(deletedAgain);
    }

    /**
     * Test of buildSentMessagesReport method, of class MessageArrays.
     */
    @Test
    public void testBuildSentMessagesReport() {
        List<Message> history = buildSampleHistory();
        MessageArrays instance = new MessageArrays(history);
        String report = instance.buildSentMessagesReport();
        assertTrue(report.contains("MessageID | Message Hash | Recipient | Message"));
        assertTrue(report.contains("1111111111"));
        assertTrue(report.contains("2222222222"));
    }

    /**
     * Test of readStoredMessagesFromJson method, of class MessageArrays.
     */
    @Test
    public void testReadStoredMessagesFromJson() throws Exception {
        String fileName = "test_messages.json";

        try (FileWriter fw = new FileWriter(fileName)) {
            fw.write("{\"time\":\"2025-11-21T10:00\",\"id\":\"111\",\"no\":1,"
                    + "\"recipient\":\"+27710000001\",\"hash\":\"AB:1HELLO\",\"text\":\"Hello JSON\",\"action\":\"STORE\"}\n");
            fw.write("{\"time\":\"2025-11-21T10:05\",\"id\":\"222\",\"no\":2,"
                    + "\"recipient\":\"+27710000002\",\"hash\":\"CD:2WORLD\",\"text\":\"Second message\",\"action\":\"STORE\"}\n");
        }

        String[] result = MessageArrays.readStoredMessagesFromJson(fileName);
        assertEquals(2, result.length);
        assertEquals("Hello JSON", result[0]);
        assertEquals("Second message", result[1]);
    }
}
