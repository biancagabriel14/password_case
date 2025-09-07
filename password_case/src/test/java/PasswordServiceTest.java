
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.vaga799383.service.PasswordService;

import static org.junit.jupiter.api.Assertions.*;

class PasswordServiceTest {

    private PasswordService service;

    @BeforeEach
    void setUp() {
        service = new PasswordService();
    }

    @Test
    void testSenhaValida() {
        assertTrue(service.isValid("AbTp9!fok"),
                "Senha válida deve retornar true");
    }

    @Test
    void testSenhaNull() {
        assertFalse(service.isValid(null),
                "Senha nula deve retornar false");
    }

    @Test
    void testSenhaComMenos9Caracteres() {
        assertFalse(service.isValid("Ab1!c"),
                "Senha com menos de 9 caracteres deve retornar false");
    }

    @Test
    void testSenhaComEspacoEmBranco() {
        assertFalse(service.isValid("AbTp9! foK"),
                "Senha com espaço em branco deve retornar false");
    }

    @Test
    void testSenhaComCaracteresRepetidos() {
        assertFalse(service.isValid("AbTp9!foo"),
                "Senha com caracteres repetidos deve retornar false");
    }

    @Test
    void testSenhaSemLetraMaiuscula() {
        assertFalse(service.isValid("abtp9!fok"),
                "Senha sem letra maiúscula deve retornar false");
    }

    @Test
    void testSenhaSemLetrasMinusculas() {
        assertFalse(service.isValid("ABTP9!FOK"),
                "Senha sem letra minúscula deve retornar false");
    }

    @Test
    void testSenhaSemNumeros() {
        assertFalse(service.isValid("AbTp!fokS"),
                "Senha sem dígito deve retornar false");
    }

    @Test
    void testSenhaSemCaracterEspecial() {
        assertFalse(service.isValid("AbTp9fokL"),
                "Senha sem caractere especial deve retornar false");
    }

    @Test
    void testSenhaSoComNumeros() {
        assertFalse(service.isValid("123456789"),
                "Senha com apenas números deve retornar false");
    }

    @Test
    void testSenhaSoComLetras() {
        assertFalse(service.isValid("Abcdefghi"),
                "Senha sem dígito e sem caractere especial deve retornar false");
    }
}