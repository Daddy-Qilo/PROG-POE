import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class LoginPart3Test {

    private Login login;

    @BeforeEach
    public void setUp() {
        login = new Login();
    }

    @Test
    public void testRegisterValid() {
        String res = login.registerUser("Kyle","Smith","kyl_1","Ch&&sec@ke99!","+27838968976");
        assertEquals("User registered successfully.", res);
    }

    @Test
    public void testLoginFailBeforeRegister() {
        assertFalse(login.loginUser("kyl_1","Ch&&sec@ke99!"));
    }

    @Test
    public void testCellValidation() {
        assertTrue(login.checkCellPhoneNumber("+27838968976"));
        assertFalse(login.checkCellPhoneNumber("0838884567"));
    }
}
