package org.vaga799383.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.util.regex.Pattern;


@Service
public class PasswordService {

    private static final Logger log = LoggerFactory.getLogger(PasswordService.class);
    private static final Pattern SPECIAL_PATTERN = Pattern.compile("[!@#$%^&*()\\-+]");

    public boolean isValid(String password) {
        boolean valid = true;

        if (password == null) {
            log.error("❌ Senha inválida: valor nulo recebido");
            return false;
        }

        boolean hasNumericDigit = false;
        boolean hasLowerLetter = false;
        boolean hasUpperLetter = false;
        boolean hasSpecialCaracter = false;
        boolean hasNoWhitespace = true;

        // contador de caracteres (ASCII estendido)
        int[] counts = new int[256];

        // regra de tamanho
        if (password.length() < 9) {
            log.info("❌ Senha inválida: tamanho menor que 9 caracteres (tamanho={})", password.length());
            valid = false;
        }

        // percorre caracteres
        for (char c : password.toCharArray()) {
            if (Character.isWhitespace(c)) {
                log.info("❌ Senha inválida: contém espaço em branco");
                hasNoWhitespace = false;
                valid = false;
            }

            if (c < 256) { // evita IndexOutOfBounds para caracteres fora do ASCII
                counts[c]++;
            }

            if (Character.isDigit(c)) hasNumericDigit = true;
            if (Character.isLowerCase(c)) hasLowerLetter = true;
            if (Character.isUpperCase(c)) hasUpperLetter = true;
        }

        hasSpecialCaracter = SPECIAL_PATTERN.matcher(password).find();

        // verificar caracteres repetidos
        StringBuilder repetidos = new StringBuilder();
        int qtdRepetidos = 0;

        for (int i = 0; i < counts.length; i++) {
            if (counts[i] > 1) {
                repetidos.append((char) i).append(" (").append(counts[i]).append("x), ");
                qtdRepetidos += counts[i] - 1;
                valid = false;
            }
        }

        if (qtdRepetidos > 0) {
            log.info("❌ Senha inválida: contém {} caracteres repetidos → [{}]",
                    qtdRepetidos,
                    repetidos.substring(0, repetidos.length() - 2));
        }

        // verificações finais
        if (!hasNumericDigit)  { log.info("❌ Senha inválida: falta pelo menos 1 dígito"); valid = false; }
        if (!hasLowerLetter)  { log.info("❌ Senha inválida: falta pelo menos 1 letra minúscula"); valid = false; }
        if (!hasUpperLetter)  { log.info("❌ Senha inválida: falta pelo menos 1 letra maiúscula"); valid = false; }
        if (!hasSpecialCaracter){ log.info("❌ Senha inválida: falta pelo menos 1 caractere especial (!@#$%^&*()-+)"); valid = false; }
        if (!hasNoWhitespace) {log.info("❌ Senha inválida: contém espaços em branco");valid = false;}

        if (valid) {
            log.info("✅ Senha válida");
        }

        return valid;
    }
}