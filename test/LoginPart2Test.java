import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class LoginPart2Test {

    private Login login;

    @BeforeEach
    public void setUp() {
        login = new Login();
    }

    @Test
    public void validUsername() {
        assertTrue(login.checkUserName("kyl_1"));
    }

    @Test
    public void invalidUsername() {
        assertFalse(login.checkUserName("kyle!!!!!!!"));
    }

    @Test
    public void validPassword() {
        assertTrue(login.checkPasswordComplexity("Ch&&sec@ke99!"));
    }

    @Test
    public void invalidPassword() {
        assertFalse(login.checkPasswordComplexity("password"));
    }

    @Test
    public void validCell() {
        assertTrue(login.checkCellPhoneNumber("+27838968976"));
    }

    @Test
    public void invalidCell() {
        assertFalse(login.checkCellPhoneNumber("08966553"));
    }

    @Test
    public void registerAndLoginFlow() {
        String r = login.registerUser("Kyle","Smith","kyl_1","Ch&&sec@ke99!","+27838968976");
        assertEquals("User registered successfully.", r);
        assertTrue(login.loginUser("kyl_1","Ch&&sec@ke99!"));
        assertEquals("Welcome Kyle Smith, it is great to see you again.", login.returnLoginStatus("kyl_1","Ch&&sec@ke99!"));
    }

    @Test
    public void messageLengthTests() {
        Message m = new Message();
        String ok = m.checkMessageLength("Hello"); assertEquals("Message ready to send.", ok);
        String longMsg = new String(new char[260]).replace('\0','a');
        String res = m.checkMessageLength(longMsg);
        assertTrue(res.startsWith("Message exceeds 250 characters"));
    }
}
