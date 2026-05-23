import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to QuickChat.");

        System.out.print("How many messages would you like to send? ");
        int numMessages = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < numMessages; i++) {
            System.out.println("\n=== Entering Message " + (i + 1) + " ===");

            System.out.print("Enter recipient number (e.g. +27712345678): ");
            String recipient = sc.nextLine();

            System.out.print("Enter your message (max 250 characters): ");
            String messageText = sc.nextLine();

            if (messageText.length() > 250) {
                System.out.println("Message too long.");
                i--;
                continue;
            }

            Message msg = new Message(recipient, messageText);

            System.out.println("\n" + msg.printMessages());
            msg.sentMessage();
        }

        System.out.println("\nTotal messages sent: " + Message.returnTotalMessages());
        sc.close();
    }
}
