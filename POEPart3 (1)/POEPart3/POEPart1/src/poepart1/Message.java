package poepart1;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Random;

public class Message {

    // ENUM for the three actions
    public enum Action { SEND, DISCARD, STORE }

    private final String messageId;   // 10-digit ID
    private final int messageNumber;  // message sequence
    private final String recipient;
    private final String text;
    private final String messageHash;
    private final Action action;
    private static int totalMessagesSent = 0;

    public Message(String messageId, int messageNumber, String recipient, String text, Action action) {
        this.messageId = messageId;
        this.messageNumber = messageNumber;
        this.recipient = recipient;
        this.text = text;
        this.action = action;
        this.messageHash = createMessageHash();
        if (action == Action.SEND) {
            totalMessagesSent++;
        }
    }

    // ---------- required checks ----------
    public boolean checkMessageID() {
        return messageId != null && messageId.matches("\\d{10}");
    }

    public boolean checkRecipientCell() {
        // +27 followed by exactly 9 digits
        return recipient != null && recipient.matches("\\+27\\d{9}");
    }

    // ---------- helpers ----------
    private String createMessageHash() {
        String prefix = messageId.substring(0, 2);
        String[] parts = text.trim().split("\\s+");
        String first = parts[0];
        String last = parts[parts.length - 1].replaceAll("[^A-Za-z0-9']", "");
        return (prefix + ":" + messageNumber + first + last).toUpperCase();
    }

    public String sendMessage() {
        switch (action) {
            case SEND:
                return "Message successfully sent.";
            case DISCARD:
                return "Press 0 to delete message.";
            case STORE:
                return "Message successfully stored.";
            default:
                return "";
        }
    }

    public void storeMessage() {
        try (FileWriter fw = new FileWriter("messages.json", true)) {
            fw.write("{\"time\":\"" + LocalDateTime.now()
                    + "\",\"id\":\"" + messageId
                    + "\",\"no\":" + messageNumber
                    + ",\"recipient\":\"" + recipient
                    + "\",\"hash\":\"" + messageHash
                    + "\",\"text\":\"" + text
                    + "\",\"action\":\"" + action + "\"}\n");
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }

    public String printMessage() {
        return "MessageID: " + messageId + "\n"
                + "Message Hash: " + messageHash + "\n"
                + "Recipient: " + recipient + "\n"
                + "Message: " + text;
    }

    // ---------- static helpers ----------
    public static String generateId10() {
        Random r = new Random();
        StringBuilder sb = new StringBuilder(10);
        for (int i = 0; i < 10; i++) {
            sb.append(r.nextInt(10));
        }
        return sb.toString();
    }

    public static int getTotalMessagesSent() {
        return totalMessagesSent;
    }

    public static String validateBody(String body) {
        if (body.length() > 250) {
            int extra = body.length() - 250;
            return "Message exceeds 250 characters by " + extra + ", please reduce size.";
        }
        return "Message ready to send.";
    }

    // ---------- getters for Part 3 / unit tests ----------
    public String getMessageId() {
        return messageId;
    }

    public int getMessageNumber() {
        return messageNumber;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getText() {
        return text;
    }

    public String getMessageHash() {
        return messageHash;
    }

    public Action getAction() {
        return action;
    }

    // Alias to match PoE wording: "returnTotalMessages()"
    public static int returnTotalMessages() {
        return totalMessagesSent;
    }
}