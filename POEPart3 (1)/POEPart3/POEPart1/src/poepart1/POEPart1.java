package poepart1;

import javax.swing.JOptionPane;
import java.util.ArrayList;
import java.util.List;
import poepart1.Message.Action;

public class POEPart1 {

    private static Registration currentUser;

    public static void main(String[] args) {
        // ----- Part 1: Registration + Login -----
        currentUser = new Registration();
        currentUser.UserDetails();

        login logged = new login(currentUser);
        logged.log();

        // ----- Part 2 & 3: QuickChat -----
        JOptionPane.showMessageDialog(null, "Welcome to QuickChat.");
        List<Message> history = new ArrayList<>();

        while (true) {
            String option = JOptionPane.showInputDialog("""
                    Welcome to QuickChat.
                    Choose an option:
                    1) Send Messages
                    2) Message Tools / Reports
                    3) Quit
                    """);
            if (option == null) break;

            switch (option.trim()) {
                case "1" -> sendMessages(history);
                case "2" -> messageTools(history);
                case "3" -> {
                    JOptionPane.showMessageDialog(null, "Goodbye!");
                    return;
                }
                default -> JOptionPane.showMessageDialog(null, "Please choose 1, 2 or 3.");
            }
        }
    }

    // ------------------- Option 1: Send Messages -------------------
    private static void sendMessages(List<Message> history) {
        int howMany = askIntBounded("How many messages would you like to enter?", 1, 20);

        for (int i = 1; i <= howMany; i++) {
            String recipient = JOptionPane.showInputDialog("Enter recipient number (e.g. +27718693002):");
            if (recipient == null) break;

            String text = JOptionPane.showInputDialog("Enter message text (<= 250 characters):");
            if (text == null) break;

            String lenMsg = Message.validateBody(text);
            JOptionPane.showMessageDialog(null, lenMsg);
            if (!lenMsg.startsWith("Message ready")) {
                text = JOptionPane.showInputDialog("Re-enter message (<= 250 characters):");
                if (text == null) break;
            }

            String actionChoice = JOptionPane.showInputDialog("""
                    Choose what to do with this message:
                    1) Send Message
                    2) Disregard Message
                    3) Store Message to send later
                    """);
            if (actionChoice == null) break;

            Action action = switch (actionChoice.trim()) {
                case "1" -> Action.SEND;
                case "2" -> Action.DISCARD;
                case "3" -> Action.STORE;
                default -> Action.DISCARD;
            };

            String id = Message.generateId10();
            Message msg = new Message(id, i, recipient.trim(), text, action);

            if (!msg.checkRecipientCell()) {
                JOptionPane.showMessageDialog(null,
                        "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.");
            }

            JOptionPane.showMessageDialog(null, msg.sendMessage());

            if (action == Action.STORE) {
                msg.storeMessage();  // write JSON for Part 3
            }

            history.add(msg);

            // Display full details after the message has been SENT
            if (action == Action.SEND) {
                JOptionPane.showMessageDialog(null, msg.printMessage());
            }
        }

        JOptionPane.showMessageDialog(null,
                "Total number of messages sent: " + Message.getTotalMessagesSent());
    }

    // ------------------- Option 2: Message tools / reports (Part 3) -------------------
    private static void messageTools(List<Message> history) {
        if (history.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No messages have been captured yet.");
            return;
        }

        while (true) {
            String choice = JOptionPane.showInputDialog("""
                    Message tools:
                    1) Display sender and recipient of all sent messages
                    2) Display the longest sent message
                    3) Search for a message ID
                    4) Search all sent messages to a particular recipient
                    5) Delete a message using the message hash
                    6) Display report for all sent messages
                    7) Send a stored message
                    8) Back to main menu
                    """);
            if (choice == null || choice.trim().equals("8")) {
                break;
            }

            MessageArrays arrays = new MessageArrays(history);

            switch (choice.trim()) {
                case "1" -> {
                    String result = arrays.displaySenderAndRecipients(currentUser.name);
                    JOptionPane.showMessageDialog(null, result);
                }
                case "2" -> {
                    String longest = arrays.getLongestSentMessage();
                    if (longest.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "No sent messages available.");
                    } else {
                        JOptionPane.showMessageDialog(null, "Longest sent message:\n" + longest);
                    }
                }
                case "3" -> {
                    String id = JOptionPane.showInputDialog("Enter message ID to search:");
                    if (id != null) {
                        String result = arrays.searchByMessageId(id.trim());
                        JOptionPane.showMessageDialog(null, result);
                    }
                }
                case "4" -> {
                    String recip = JOptionPane.showInputDialog("Enter recipient number to search (e.g. +27834567890):");
                    if (recip != null) {
                        String result = arrays.searchMessagesForRecipient(recip.trim());
                        JOptionPane.showMessageDialog(null, result);
                    }
                }
                case "5" -> {
                    String hash = JOptionPane.showInputDialog("Enter message hash to delete:");
                    if (hash != null) {
                        boolean deleted = deleteFromHistoryByHash(history, hash.trim());
                        if (deleted) {
                            JOptionPane.showMessageDialog(null, "Message with hash " + hash + " successfully deleted.");
                        } else {
                            JOptionPane.showMessageDialog(null, "No message found with that hash.");
                        }
                    }
                }
                case "6" -> {
                    String report = arrays.buildSentMessagesReport();
                    JOptionPane.showMessageDialog(null, report);
                }
                case "7" -> {
                    sendStoredMessage(history);
                }
                default -> JOptionPane.showMessageDialog(null, "Please choose an option from 1 to 8.");
            }
        }
    }

    // delete from actual history list (so future arrays also reflect deletion)
    private static boolean deleteFromHistoryByHash(List<Message> history, String hash) {
        for (int i = 0; i < history.size(); i++) {
            if (history.get(i).getMessageHash().equals(hash)) {
                history.remove(i);
                return true;
            }
        }
        return false;
    }

    // g. When a message is stored, allow selecting that stored message and sending it later
    private static void sendStoredMessage(List<Message> history) {
        List<Message> stored = new ArrayList<>();

        for (Message m : history) {
            if ("Message successfully stored.".equals(m.sendMessage())) {
                stored.add(m);
            }
        }

        if (stored.isEmpty()) {
            JOptionPane.showMessageDialog(null, "There are no stored messages to send.");
            return;
        }

        StringBuilder sb = new StringBuilder("Select a stored message to send:\n");
        for (int i = 0; i < stored.size(); i++) {
            Message m = stored.get(i);
            String preview = m.getText();
            if (preview.length() > 30) {
                preview = preview.substring(0, 30) + "...";
            }
            sb.append(i + 1).append(") ").append(m.getRecipient())
              .append(" - ").append(preview).append("\n");
        }

        String choice = JOptionPane.showInputDialog(sb.toString());
        if (choice == null) return;

        try {
            int index = Integer.parseInt(choice.trim()) - 1;
            if (index < 0 || index >= stored.size()) {
                JOptionPane.showMessageDialog(null, "Invalid selection.");
                return;
            }

            Message original = stored.get(index);

            String newId = Message.generateId10();
            int newMsgNumber = history.size() + 1;

            Message sentMsg = new Message(newId, newMsgNumber,
                    original.getRecipient(), original.getText(), Action.SEND);

            history.add(sentMsg);

            JOptionPane.showMessageDialog(null,
                    "Stored message sent:\n" + sentMsg.printMessage());

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Invalid number entered.");
        }
    }

    // ------------------- Helper: numeric input -------------------
    private static int askIntBounded(String prompt, int min, int max) {
        while (true) {
            String s = JOptionPane.showInputDialog(prompt + " (" + min + "-" + max + ")");
            if (s == null) return min;
            try {
                int n = Integer.parseInt(s.trim());
                if (n >= min && n <= max) return n;
            } catch (NumberFormatException ignored) {
            }
            JOptionPane.showMessageDialog(null, "Please enter a valid number between " + min + " and " + max + ".");
        }
    }
}