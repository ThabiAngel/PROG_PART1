package poepart1;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class MessageArrays {

    private String[] messageIds;
    private String[] messageHashes;
    private String[] recipients;
    private String[] texts;
    private Message.Action[] actions;

    public MessageArrays(List<Message> history) {
        int n = history.size();
        messageIds = new String[n];
        messageHashes = new String[n];
        recipients = new String[n];
        texts = new String[n];
        actions = new Message.Action[n];

        for (int i = 0; i < n; i++) {
            Message m = history.get(i);
            messageIds[i] = m.getMessageId();
            messageHashes[i] = m.getMessageHash();
            recipients[i] = m.getRecipient();
            texts[i] = m.getText();
            actions[i] = m.getAction();
        }
    }

    private int[] getSentIndexes() {
        int count = 0;
        for (Message.Action a : actions) {
            if (a == Message.Action.SEND) {
                count++;
            }
        }
        int[] idx = new int[count];
        int j = 0;
        for (int i = 0; i < actions.length; i++) {
            if (actions[i] == Message.Action.SEND) {
                idx[j++] = i;
            }
        }
        return idx;
    }

    // a. Display the sender and recipient of all sent messages.
    public String displaySenderAndRecipients(String senderName) {
        int[] sentIdx = getSentIndexes();
        if (sentIdx.length == 0) {
            return "No sent messages available.";
        }
        StringBuilder sb = new StringBuilder();
        for (int i : sentIdx) {
            sb.append("Sender: ").append(senderName)
              .append(" | Recipient: ").append(recipients[i])
              .append("\n");
        }
        return sb.toString();
    }

    // b. Display the longest sent message.
    public String getLongestSentMessage() {
        int[] sentIdx = getSentIndexes();
        String longest = "";
        for (int i : sentIdx) {
            if (texts[i] != null && texts[i].length() > longest.length()) {
                longest = texts[i];
            }
        }
        return longest;
    }

    // c. Search for a message ID and display the corresponding recipient and message.
    public String searchByMessageId(String searchId) {
        for (int i = 0; i < messageIds.length; i++) {
            if (messageIds[i] != null && messageIds[i].equals(searchId)) {
                return "Recipient: " + recipients[i] + "\nMessage: " + texts[i];
            }
        }
        return "Message ID not found.";
    }

    // d. Search for all the messages sent to a particular recipient.
    public String searchMessagesForRecipient(String recipientNumber) {
        int[] sentIdx = getSentIndexes();
        StringBuilder sb = new StringBuilder();
        for (int i : sentIdx) {
            if (recipients[i] != null && recipients[i].equals(recipientNumber)) {
                sb.append("MessageID: ").append(messageIds[i])
                  .append(" | Message: ").append(texts[i])
                  .append("\n");
            }
        }
        if (sb.length() == 0) {
            return "No sent messages found for that recipient.";
        }
        return sb.toString();
    }

    // e. Delete a message using the message hash. (array version)
    public boolean deleteByMessageHash(String hash) {
        for (int i = 0; i < messageHashes.length; i++) {
            if (messageHashes[i] != null && messageHashes[i].equals(hash)) {
                messageHashes[i] = null;
                texts[i] = null;
                recipients[i] = null;
                actions[i] = null;
                return true;
            }
        }
        return false;
    }

    // f. Display a report that lists the full details of all the sent messages.
    public String buildSentMessagesReport() {
        int[] sentIdx = getSentIndexes();
        if (sentIdx.length == 0) {
            return "No sent messages available.";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("MessageID | Message Hash | Recipient | Message\n");
        sb.append("------------------------------------------------\n");
        for (int i : sentIdx) {
            sb.append(messageIds[i]).append(" | ")
              .append(messageHashes[i]).append(" | ")
              .append(recipients[i]).append(" | ")
              .append(texts[i]).append("\n");
        }
        return sb.toString();
    }

    // ChatGPT requirement: read JSON file into an array of stored messages
    public static String[] readStoredMessagesFromJson(String fileName) {
        List<String> stored = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                int start = line.indexOf("\"text\":\"");
                if (start != -1) {
                    start += 8; // move past "text":" 
                    int end = line.indexOf("\"", start);
                    if (end > start) {
                        String msg = line.substring(start, end);
                        stored.add(msg);
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading JSON file: " + e.getMessage());
        }

        return stored.toArray(new String[0]);
    }
}