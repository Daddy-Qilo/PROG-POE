import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Login login = new Login();
        List<Message> sentMessages = new ArrayList<>();
        List<Message> storedMessages = new ArrayList<>();
        List<Message> disregardedMessages = new ArrayList<>();

        System.out.println("Welcome to QuickChat.");

        // Ask how many messages user may enter (used later)
        System.out.print("Enter how many messages you want to be able to enter this session: ");
        int maxMessages = 0;
        try {
            maxMessages = Integer.parseInt(sc.nextLine());
        } catch (Exception e) {
            maxMessages = 5;
        }

        boolean running = true;
        boolean loggedIn = false;

        while (running) {
            System.out.println("\nMain Menu:");
            System.out.println("1) Register");
            System.out.println("2) Login");
            System.out.println("3) Quit");
            System.out.print("Enter option: ");
            String opt = sc.nextLine();

            switch (opt) {
                case "1": // Register
                    System.out.print("First name: ");
                    String fn = sc.nextLine();
                    System.out.print("Last name: ");
                    String ln = sc.nextLine();
                    System.out.print("Username: ");
                    String un = sc.nextLine();
                    System.out.print("Password: ");
                    String pw = sc.nextLine();
                    System.out.print("Cell (+27xxxxxxxxx): ");
                    String cell = sc.nextLine();
                    String reg = login.registerUser(fn, ln, un, pw, cell);
                    System.out.println(reg);
                    break;

                case "2": // Login
                    System.out.print("Username: ");
                    String lu = sc.nextLine();
                    System.out.print("Password: ");
                    String lp = sc.nextLine();
                    if (login.loginUser(lu, lp)) {
                        System.out.println(login.returnLoginStatus(lu, lp));
                        loggedIn = true;
                        // message menu
                        int messageCounter = 0;
                        for (int i=0;i<maxMessages;i++) {
                            System.out.println("\nMessage #" + (i+1));
                            System.out.print("Recipient (+27xxxxxxxxx): ");
                            String recipient = sc.nextLine();
                            System.out.print("Message: ");
                            String text = sc.nextLine();

                            Message m = new Message();
                            m.generateMessageId();
                            m.setRecipient(recipient);
                            m.setMessageText(text);
                            messageCounter++;
                            m.setNumMessages(messageCounter);
                            String lengthCheck = m.checkMessageLength(text);
                            if (!lengthCheck.equals("Message ready to send.")) {
                                System.out.println(lengthCheck);
                                i--; // allow retry for this message slot
                                continue;
                            }

                            String hash = m.createMessageHash(m.getMessageId(), messageCounter, text);
                            System.out.println("Message Hash: " + hash);
                            System.out.println("Choose: 1) Send  2) Disregard  3) Store");
                            String choice = sc.nextLine();
                            if (choice.equals("1")) {
                                sentMessages.add(m);
                                System.out.println("Message successfully sent.");
                            } else if (choice.equals("2")) {
                                disregardedMessages.add(m);
                                System.out.println("Press 0 to delete message."); // as per brief
                            } else {
                                storedMessages.add(m);
                                System.out.println("Message successfully stored.");
                            }
                            if (i==maxMessages-1) break;
                        }
                        // after loop show total
                        System.out.println("Total messages sent: " + sentMessages.size());
                    } else {
                        System.out.println(login.returnLoginStatus(lu, lp));
                    }
                    break;

                case "3": // Quit
                    System.out.println("Goodbye!"); running=false; break;

                default:
                    System.out.println("Invalid option. Try again."); break;
            }
        }
        sc.close();
    }
}
