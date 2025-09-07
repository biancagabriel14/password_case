
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.vaga799383.PasswordApplication;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(classes = PasswordApplicationTest.class)
class PasswordApplicationTest {

    @Test
    void contextLoads() {
        // Se o contexto não carregar, o teste falha automaticamente
    }

    @Test
    void testMainMethodRunsWithoutErrors() {
        assertDoesNotThrow(() -> PasswordApplication.main(new String[]{}),
                "O método main deve rodar sem lançar exceções");
    }
}