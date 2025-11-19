import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.nio.file.Files;
import java.nio.file.Paths;

public class MessageFileTest {

    @Test
    public void testSaveAndLoad() throws Exception {
        ArrayList<Message> list = new ArrayList<>();
        list.add(new Message("+27834567890","Test message","Hello","sent"));
        FileHandler.saveMessages(list);
        ArrayList<Message> loaded = FileHandler.loadMessages();
        assertTrue(loaded.size() >= 1);
        // cleanup file (optional)
        try { Files.deleteIfExists(Paths.get("messages.txt")); } catch(Exception e){}
    }
}
