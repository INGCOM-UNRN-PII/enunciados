package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ValidadorCuitTest {
    @Test
    @DisplayName("Valida CUIT con y sin guiones")
    void cuitsValidos() {
        assertTrue(ValidadorCuit.esCuitValido("20-12345678-6"));
        assertTrue(ValidadorCuit.esCuitValido("20123456786"));
        assertTrue(ValidadorCuit.esCuitValido("27-20000000-0"));
    }

    @Test
    @DisplayName("Rechaza dígito verificador incorrecto o formato inválido")
    void cuitsInvalidos() {
        assertFalse(ValidadorCuit.esCuitValido("20-12345678-0"));
        assertFalse(ValidadorCuit.esCuitValido("20-1234567-6"));
        assertFalse(ValidadorCuit.esCuitValido(null));
    }

    @Test
    @DisplayName("Formatea CUIT válido")
    void formatea() {
        assertEquals("20-12345678-6", ValidadorCuit.formatearCuit("20123456786"));
    }

    @Test
    @DisplayName("Lanza excepción al formatear CUIT inválido")
    void formateaInvalido() {
        assertThrows(IllegalArgumentException.class, () -> ValidadorCuit.formatearCuit("20-12345678-9"));
    }
}
