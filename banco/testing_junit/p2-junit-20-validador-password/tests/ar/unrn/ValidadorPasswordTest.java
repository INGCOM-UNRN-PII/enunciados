package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class ValidadorPasswordTest {

    private final ValidadorPassword validador = new ValidadorPassword();

    @ParameterizedTest
    @ValueSource(strings = {"Abcd123!", "Segura#2026", "Unrn_Java9"})
    @DisplayName("Acepta contraseñas que cumplen todas las reglas")
    void passwordsValidas(String pwd) {
        assertTrue(validador.esSegura(pwd));
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(strings = {
            "",
            "Ab1!",         // muy corta
            "abcd123!",     // sin mayúscula
            "ABCD123!",     // sin minúscula
            "Abcdefg!",     // sin dígito
            "Abcd1234",     // sin símbolo
            "Abcd 123!"     // con espacio
    })
    @DisplayName("Rechaza contraseñas nulas o que incumplen alguna regla")
    void passwordsInvalidas(String pwd) {
        assertFalse(validador.esSegura(pwd));
    }

    @Test
    @DisplayName("Borde exacto de longitud 8")
    void bordeLongitudOcho() {
        assertTrue(validador.esSegura("Aa1!aaaa"));
        assertFalse(validador.esSegura("Aa1!aaa"));
    }
}
