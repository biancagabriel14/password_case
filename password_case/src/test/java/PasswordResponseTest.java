
import org.junit.jupiter.api.Test;
import org.vaga799383.dto.PasswordResponse;

import static org.junit.jupiter.api.Assertions.*;

class PasswordResponseTest {

    @Test
    void testValidTrue() {
        PasswordResponse response = new PasswordResponse(true);
        assertTrue(response.isValid(), "O valor 'valid' deveria ser true");
    }

    @Test
    void testValidFalse() {
        PasswordResponse response = new PasswordResponse(false);
        assertFalse(response.isValid(), "O valor 'valid' deveria ser false");
    }
}