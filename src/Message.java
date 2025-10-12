import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Message {
    private String messageId;
    private int numMessages;
    private String recipient;
    private String messageText;
    private String messageHash;
    private boolean sent;

    public Message() {}

    // Generate a random 10-digit message id
    public String generateMessageId() {
        Random rnd = new Random();
        long n = (long)(1_000_000_000L + rnd.nextDouble() * 9_000_000_000L);
        this.messageId = Long.toString(n);
        return this.messageId;
    }

    // Check ID length <= 10 characters
    public boolean checkMessageID(String id) {
        if (id == null) return false;
        return id.length() <= 10;
    }

    // Check recipient cell correct (same format as earlier)
    public boolean checkRecipientCell(String recipient) {
        if (recipient == null) return false;
        return recipient.matches("^\\+27\\d{9}$");
    }

    // Ensure message <=250 chars per brief
    public String checkMessageLength(String text) {
        if (text == null) return "Message ready to send.";
        int len = text.length();
        if (len <= 250) return "Message ready to send.";
        int over = len - 250;
        return String.format("Message exceeds 250 characters by %d, please reduce size.", over);
    }

    // Create message hash: first two numbers of id : message number : first+last words caps
    public String createMessageHash(String messageId, int messageNumber, String messageText) {
        if (messageId == null || messageText == null) return "";
        String firstTwo = messageId.length() >= 2 ? messageId.substring(0,2) : messageId;
        String[] words = messageText.trim().split("\\s+"); 
        String firstWord = words.length>0 ? words[0].replaceAll("[^a-zA-Z]",""):"";
        String lastWord = words.length>0 ? words[words.length-1].replaceAll("[^a-zA-Z]",""):"";
        String hash = String.format("%s:%d:%s%s", firstTwo, messageNumber, firstWord, lastWord).toUpperCase();
        this.messageHash = hash;
        return hash;
    }

    // Save messages list to JSON file (simple array of objects)
    public static boolean saveMessagesToJson(List<Message> messages, String filename) {
        List<String> jsonItems = new ArrayList<>();
        for (Message m : messages) {
            String item = String.format("{\"messageId\":\"%s\",\"messageHash\":\"%s\",\"recipient\":\"%s\",\"messageText\":\"%s\"}",
                    escape(m.messageId), escape(m.messageHash), escape(m.recipient), escape(m.messageText));
            jsonItems.add(item);
        }
        String json = "[" + String.join(",", jsonItems) + "]";
        try (FileWriter fw = new FileWriter(filename)) {
            fw.write(json);
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    // Read JSON file into List<Message> (basic parsing for our simple format)
    public static List<Message> readMessagesFromJson(String filename) {
        List<Message> list = new ArrayList<>();
        try {
            String content = new String(Files.readAllBytes(Paths.get(filename)));
            if (content.trim().isEmpty()) return list;
            String inner = content.trim();
            if (inner.startsWith("[")) inner = inner.substring(1);
            if (inner.endsWith("]")) inner = inner.substring(0, inner.length()-1);
            if (inner.trim().isEmpty()) return list;
            String[] items = inner.split("\\},\\{"); 
            for (String raw : items) {
                String s = raw.replaceAll("^[\\{]+|[\\}]+$", "").trim();
                String[] parts = s.split(",(?=\\\"\\w+\\\":)"); 
                Message m = new Message();
                for (String p : parts) {
                    String[] kv = p.split(":",2);
                    if (kv.length<2) continue;
                    String key = kv[0].replaceAll("[\"\\{\\}]","");
                    String val = kv[1].trim();
                    val = val.replaceAll("^[\"]+|[\"]+$", ""); 
                    if (key.equals("messageId")) m.messageId = val;
                    else if (key.equals("messageHash")) m.messageHash = val;
                    else if (key.equals("recipient")) m.recipient = val;
                    else if (key.equals("messageText")) m.messageText = val;
                }
                list.add(m);
            }
        } catch (Exception e) {
            // ignore and return what we have
        }
        return list;
    }

    private static String escape(String s) {
        if (s==null) return "";
        return s.replace("\\","\\\\").replace("\"","\\\"").replace("\n","\\n").replace("\r","\\r");
    }

    // Getters/setters
    public void setNumMessages(int n) { this.numMessages = n; }
    public void setRecipient(String r) { this.recipient = r; }
    public void setMessageText(String t) { this.messageText = t; }
    public String getMessageId() { return messageId; }
    public String getMessageHash() { return messageHash; }
    public String getRecipient() { return recipient; }
    public String getMessageText() { return messageText; }
}
