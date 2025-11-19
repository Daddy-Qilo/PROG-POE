import java.util.UUID;

public class Message {
    private String id;
    private String recipient;
    private String messageText;
    private String status; // sent, stored, disregarded

    // runtime constructor for new messages
    public Message(String recipient, String messageText, String status) {
        this.id = generateId();
        this.recipient = recipient;
        this.messageText = messageText;
        this.status = status;
    }

    // loader constructor when reading from file
    public Message(String id, String recipient, String messageText, String status) {
        this.id = id;
        this.recipient = recipient;
        this.messageText = messageText;
        this.status = status;
    }

    private String generateId() {
        return String.format("%010d", Math.abs(UUID.randomUUID().getMostSignificantBits()) % 1000000000L);
    }

    public String getId() { return id; }
    public String getRecipient() { return recipient; }
    public String getMessageText() { return messageText; }
    public String getStatus() { return status; }

    @Override
    public String toString() {
        return "MessageID: " + id + " | Recipient: " + recipient + " | Status: " + status + "\n" + messageText;
    }
}
