package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FormateadorTelefonoTest {
    @Test
    @DisplayName("Normaliza distintos formatos argentinos al formato canónico")
    void normalizaFormatos() {
        assertEquals("+54 9 2920123456", FormateadorTelefono.normalizar("+54 9 (2920) 12-3456"));
        assertEquals("+54 9 1144556677", FormateadorTelefono.normalizar("011 4455-6677"));
        assertEquals("+54 9 2920123456", FormateadorTelefono.normalizar("2920123456"));
    }

    @Test
    @DisplayName("Valida teléfonos correctos")
    void validos() {
        assertTrue(FormateadorTelefono.esValido("+54 11 1234-5678"));
        assertTrue(FormateadorTelefono.esValido("5492920123456"));
    }

    @Test
    @DisplayName("Rechaza longitudes incorrectas o letras")
    void invalidos() {
        assertFalse(FormateadorTelefono.esValido("12345"));
        assertFalse(FormateadorTelefono.esValido("2920-abc-123"));
        assertFalse(FormateadorTelefono.esValido(null));
    }

    @Test
    @DisplayName("Lanza excepción al normalizar entrada inválida")
    void normalizaInvalido() {
        assertThrows(IllegalArgumentException.class, () -> FormateadorTelefono.normalizar("999"));
    }
}
