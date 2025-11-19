import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Login login = new Login();
        ArrayList<Message> savedMessages = FileHandler.loadMessages();

        System.out.println("Welcome to QuickChat.");

        boolean running = true;

        while (running) {
            System.out.println("\nMain Menu:");
            System.out.println("1) Register");
            System.out.println("2) Login");
            System.out.println("3) View saved messages");
            System.out.println("4) Quit");
            System.out.print("Enter option: ");
            String opt = sc.nextLine();

            switch (opt) {
                case "1":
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
                case "2":
                    System.out.print("Username: ");
                    String lu = sc.nextLine();
                    System.out.print("Password: ");
                    String lp = sc.nextLine();
                    if (login.loginUser(lu, lp)) {
                        System.out.println(login.returnLoginStatus(lu, lp));
                        // message session
                        int msgCount = 0;
                        System.out.print("How many messages would you like to enter this session? ");
                        try { msgCount = Integer.parseInt(sc.nextLine()); } catch (Exception e) { msgCount = 1; }
                        for (int i=0;i<msgCount;i++) {
                            System.out.println("\nMessage #" + (i+1));
                            System.out.print("Recipient (+27xxxxxxxxx): ");
                            String recipient = sc.nextLine();
                            System.out.print("Message: ");
                            String text = sc.nextLine();
                            // check length
                            if (text.length() > 250) {
                                System.out.println("Message exceeds 250 characters by " + (text.length()-250) + ", please reduce size.");
                                i--; continue;
                            }
                            Message m = new Message(recipient, text, "sent"); // default sent, will update based on choice
                            String hash = m.getId();
                            System.out.println("Message ID: " + hash);
                            System.out.println("Choose: 1) Send  2) Disregard  3) Store");
                            String choice = sc.nextLine();
                            if (choice.equals("1")) {
                                m = new Message(m.getId(), recipient, text, "sent");
                                savedMessages.add(m);
                                System.out.println("Message successfully sent.");
                            } else if (choice.equals("2")) {
                                m = new Message(m.getId(), recipient, text, "disregarded");
                                savedMessages.add(m);
                                System.out.println("Press 0 to delete message."); // as brief
                            } else {
                                m = new Message(m.getId(), recipient, text, "stored");
                                savedMessages.add(m);
                                System.out.println("Message successfully stored.");
                            }
                        }
                        System.out.println("Total messages stored this session: " + savedMessages.size());
                    } else {
                        System.out.println(login.returnLoginStatus(lu, lp));
                    }
                    break;
                case "3" :
                    if (savedMessages.isEmpty()) {
                        System.out.println("No saved messages found.");
                    } else {
                        System.out.println("Saved messages:");
                        for (Message m : savedMessages) {
                            System.out.println(m);
                        }
                    }
                    break;
                case "4" :
                    // save and quit
                    FileHandler.saveMessages(savedMessages);
                    System.out.println("Messages saved. Goodbye!"); running=false; break;
                default:
                    System.out.println("Invalid option. Try again."); break;
            }
        }
        sc.close();
    }
}
