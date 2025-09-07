package org.vaga799383.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.vaga799383.dto.PasswordRequest;
import org.vaga799383.dto.PasswordResponse;
import org.vaga799383.service.PasswordService;


@RestController
@RequestMapping("/v1/password")
public class PasswordController {

    private static final Logger log = LoggerFactory.getLogger(PasswordController.class);
    private final PasswordService service;

    public PasswordController(PasswordService service) {
        this.service = service;
    }

    @PostMapping("/validate")
    public ResponseEntity<PasswordResponse> validate(@RequestBody PasswordRequest request) {
        log.info("Recebida requisição de validação de senha");

        if (request.getPassword() == null) {
            log.warn("Requisição inválida: campo password ausente");
            return ResponseEntity.badRequest().build();
        }

        boolean valid = service.isValid(request.getPassword());
        log.info("Resultado da validação: {}", valid);

        return ResponseEntity.ok(new PasswordResponse(valid));
    }
}
