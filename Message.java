import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;

public class Message {

    private String messageID;
    private String recipientNumber;
    private String messageText;
    private String messageHash;

    private static ArrayList<Message> allMessages = new ArrayList<>();
    private static int totalMessagesSent = 0;

    public Message(String recipient, String msg) {
        this.messageID = generateMessageID();
        this.recipientNumber = checkRecipientCell(recipient);
        this.messageText = msg;
        this.messageHash = createMessageHash();
        allMessages.add(this);
    }

    private String generateMessageID() {
        Random rand = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 10; i++) {
            sb.append(rand.nextInt(10));
        }
        return sb.toString();
    }

    public boolean checkMessageID() {
        return messageID != null && messageID.length() == 10;
    }

    public String checkRecipientCell(String number) {
        if (number == null || number.length() > 10 || !number.startsWith("+")) {
            return "ERROR: Cell number must start with + and be <= 10 characters";
        }
        return number;
    }

    public String createMessageHash() {
        String firstTwo = messageID.substring(0, 2);
        int msgNumber = allMessages.size();

        String[] words = messageText.trim().split("\\s+");
        String firstWord = words[0].toUpperCase();
        String lastWord = words[words.length - 1].toUpperCase();

        return firstTwo + ":" + msgNumber + ":" + firstWord + lastWord;
    }

    public String sentMessage() {
        Scanner sc = new Scanner(System.in);
        System.out.println("\nChoose what to do with this message:");
        System.out.println("1. Send Message");
        System.out.println("2. Disregard Message");
        System.out.println("3. Store Message");
        System.out.print("Enter choice: ");

        int choice = sc.nextInt();
        sc.nextLine();

        switch (choice) {
            case 1:
                totalMessagesSent++;
                System.out.println("Message successfully sent.");
                return "Message successfully sent.";

            case 2:
                System.out.println("Press 0 to delete the message.");
                return "Press 0 to delete the message.";

            case 3:
                storeMessageJSON();
                System.out.println("Message successfully stored.");
                return "Message successfully stored.";

            default:
                System.out.println("Invalid choice.");
                return "Invalid choice.";
        }
    }

    private void storeMessageJSON() {
        try (FileWriter fw = new FileWriter("messages.json", true)) {
            String json = String.format(
                "{\"messageID\":\"%s\",\"recipient\":\"%s\",\"message\":\"%s\",\"hash\":\"%s\"}\n",
                messageID, recipientNumber, messageText.replace("\"", "\\\""), messageHash);
            fw.write(json);
        } catch (IOException e) {
            System.out.println("Error saving to JSON: " + e.getMessage());
        }
    }

    public String printMessages() {
        return String.format("Message ID: %s | Hash: %s | To: %s | Message: %s",
                messageID, messageHash, recipientNumber, messageText);
    }

    public static int returnTotalMessages() {
        return totalMessagesSent;
    }

    public static ArrayList<Message> getAllMessages() {
        return allMessages;
    }

    public String getMessageID() { return messageID; }
    public String getMessageHash() { return messageHash; }
    public String getRecipientNumber() { return recipientNumber; }
    public String getMessageText() { return messageText; }
}
