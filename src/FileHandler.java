import java.io.*;
import java.util.ArrayList;

public class FileHandler {
    private static final String FILE_NAME = "messages.txt";

    public static void saveMessages(ArrayList<Message> messages) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Message m : messages) {
                // pipe-separated, escape pipes inside message by replacing
                String safeText = m.getMessageText().replace("|", "\\|").replace("\\n", "\\n");
                writer.write(m.getId() + "|" + m.getRecipient() + "|" + safeText + "|" + m.getStatus());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving messages: " + e.getMessage());
        }
    }

    public static ArrayList<Message> loadMessages() {
        ArrayList<Message> list = new ArrayList<>();
        File f = new File(FILE_NAME);
        if (!f.exists()) return list;
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // naive split: handle escaped pipe
                String[] parts = line.split("(?<!\\\\)\\|", -1);
                for (int i=0;i<parts.length;i++) parts[i] = parts[i].replace("\\|","|").replace("\\n","\n");
                if (parts.length >= 4) {
                    String id = parts[0];
                    String recipient = parts[1];
                    String text = parts[2];
                    String status = parts[3];
                    list.add(new Message(id, recipient, text, status));
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading messages: " + e.getMessage());
        }
        return list;
    }
}
