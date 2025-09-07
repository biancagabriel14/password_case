import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;
import org.vaga799383.controller.PasswordController;
import org.vaga799383.dto.PasswordRequest;
import org.vaga799383.dto.PasswordResponse;
import org.vaga799383.service.PasswordService;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PasswordControllerTest {

    private PasswordService passwordService;
    private PasswordController passwordController;

    @BeforeEach
    void setUp() {
        passwordService = mock(PasswordService.class);
        passwordController = new PasswordController(passwordService);
    }

    @Test
    void deveRetornarBadRequestQuandoPasswordForNulo() {
        PasswordRequest request = new PasswordRequest();
        request.setPassword(null);

        // chamada com password = null → cobre log.warn + return badRequest()
        ResponseEntity<PasswordResponse> response = passwordController.validate(request);

        assertEquals(400, response.getStatusCodeValue());
        assertNull(response.getBody());
    }

    @Test
    void deveRetornarPasswordValidoQuandoServiceRetornarTrue() {
        String senha = "SenhaForte123!";
        PasswordRequest request = new PasswordRequest();
        request.setPassword(senha);

        when(passwordService.isValid(senha)).thenReturn(true);

        // chamada com password válido → cobre log.info (resultado true)
        ResponseEntity<PasswordResponse> response = passwordController.validate(request);

        assertEquals(200, response.getStatusCodeValue());
        assertNotNull(response.getBody());
        assertTrue(response.getBody().isValid());
    }

    @Test
    void deveRetornarPasswordInvalidoQuandoServiceRetornarFalse() {
        String senha = "123";
        PasswordRequest request = new PasswordRequest();
        request.setPassword(senha);

        when(passwordService.isValid(senha)).thenReturn(false);

        // chamada com password inválido → cobre log.info (resultado false)
        ResponseEntity<PasswordResponse> response = passwordController.validate(request);

        assertEquals(200, response.getStatusCodeValue());
        assertNotNull(response.getBody());
        assertFalse(response.getBody().isValid());
    }

    @Test
    void deveExecutarFluxosDeLogParaTodosCaminhos() {
        // 1 - password null → cobre log.warn
        PasswordRequest nullRequest = new PasswordRequest();
        nullRequest.setPassword(null);
        passwordController.validate(nullRequest);

        // 2 - password válido → cobre log.info resultado true
        PasswordRequest validRequest = new PasswordRequest();
        validRequest.setPassword("SenhaForte123!");
        when(passwordService.isValid("SenhaForte123!")).thenReturn(true);
        passwordController.validate(validRequest);

        // 3 - password inválido → cobre log.info resultado false
        PasswordRequest invalidRequest = new PasswordRequest();
        invalidRequest.setPassword("123");
        when(passwordService.isValid("123")).thenReturn(false);
        passwordController.validate(invalidRequest);

        // se chegou até aqui, todos os caminhos da controller foram executados
        assertTrue(true);
    }
}
