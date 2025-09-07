import org.junit.jupiter.api.Test;
import org.vaga799383.dto.PasswordRequest;


import static org.junit.jupiter.api.Assertions.*;

class PasswordRequestTest {

    @Test
    void testSetAndGetPassword() {
        PasswordRequest request = new PasswordRequest();
        String expectedPassword = "MinhaSenha123!";
        request.setPassword(expectedPassword);

        assertEquals(expectedPassword, request.getPassword(), "O getter deve retornar a senha definida");
    }

    @Test
    void testDefaultPasswordIsNull() {
        PasswordRequest request = new PasswordRequest();
        assertNull(request.getPassword(), "Por padrão, a senha deve ser nula");
    }
}