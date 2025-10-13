package poepart1;

import javax.swing.JOptionPane;
import java.util.ArrayList;
import java.util.List;
import poepart1.Message.Action;

public class POEPart1 {

    public static void main(String[] args) {
        // ----- Part 1 recap -----
        Registration register = new Registration();
        register.UserDetails();
        login logged = new login(register);
        logged.log();

        // ----- Part 2 -----
        JOptionPane.showMessageDialog(null, "Welcome to QuickChat.");
        List<Message> history = new ArrayList<>();

        while (true) {
            String option = JOptionPane.showInputDialog("""
                    Welcome to QuickChat.
                    Choose an option:
                    1) Send Messages
                    2) Show recently sent messages (Coming Soon)
                    3) Quit
                    """);
            if (option == null) break;

            switch (option.trim()) {
                case "1" -> sendMessages(history);
                case "2" -> JOptionPane.showMessageDialog(null, "Coming Soon.");
                case "3" -> { JOptionPane.showMessageDialog(null, "Goodbye!"); return; }
                default -> JOptionPane.showMessageDialog(null, "Please choose 1, 2 or 3.");
            }
        }
    }

    private static void sendMessages(List<Message> history) {
        int howMany = askIntBounded("How many messages would you like to enter?", 1, 20);
        for (int i = 1; i <= howMany; i++) {
            String recipient = JOptionPane.showInputDialog("Enter recipient number (e.g. +27718693002):");
            if (recipient == null) break;

            String text = JOptionPane.showInputDialog("Enter message text (<= 250 characters):");
            if (text == null) break;

            String lenMsg = Message.validateBody(text);
            JOptionPane.showMessageDialog(null, lenMsg);
            if (!lenMsg.startsWith("Message ready"))
                text = JOptionPane.showInputDialog("Re-enter message (<= 250 characters):");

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

            if (!msg.checkRecipientCell())
                JOptionPane.showMessageDialog(null,
                        "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.");

            JOptionPane.showMessageDialog(null, msg.sendMessage());
            if (action == Action.STORE) msg.storeMessage();
            history.add(msg);

            if (action == Action.SEND)
                JOptionPane.showMessageDialog(null, msg.printMessage());
        }

        JOptionPane.showMessageDialog(null,
                "Total number of messages sent: " + Message.getTotalMessagesSent());
    }

    private static int askIntBounded(String prompt, int min, int max) {
        while (true) {
            String s = JOptionPane.showInputDialog(prompt + " (" + min + "-" + max + ")");
            if (s == null) return min;
            try {
                int n = Integer.parseInt(s.trim());
                if (n >= min && n <= max) return n;
            } catch (NumberFormatException ignored) {}
            JOptionPane.showMessageDialog(null, "Please enter a valid number between " + min + " and " + max + ".");
        }
    }
}