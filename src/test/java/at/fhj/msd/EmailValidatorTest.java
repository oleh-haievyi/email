package at.fhj.msd;

import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class EmailValidatorTest {
    @Test
    public void testValidEmail() {
        EmailValidator a = new EmailValidator();
        assertTrue(a.isValid("oleh@gmail.com"));
    }
}
