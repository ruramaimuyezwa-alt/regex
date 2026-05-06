import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EmailValidationTest {

    @Test
    void validEmails() {
        assertTrue(EmailValidator.isValidEmail("test@example.com"));
        assertTrue(EmailValidator.isValidEmail("test@stu.vistula.edu.pl"));
    }

    @Test
    void invalidEmails() {
        assertFalse(EmailValidator.isValidEmail("test@examplecom"));
        assertFalse(EmailValidator.isValidEmail("test@vistula..pl"));
    }
}
