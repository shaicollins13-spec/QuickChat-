import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MessageTest {

    @Test
    void testMessageID() {
        Message msg = new Message("+27712345678", "Hello");
        assertTrue(msg.checkMessageID());
    }

    @Test
    void testHash() {
        Message msg = new Message("+27712345678", "Hello World");
        assertNotNull(msg.getMessageHash());
    }
}
