package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ValidadorPatenteTest {
    @Test
    @DisplayName("Acepta formato viejo y normaliza")
    void formatoViejo() {
        assertTrue(ValidadorPatente.esPatenteArgentinaValida("abc 123"));
        assertEquals("ABC123", ValidadorPatente.normalizar(" abc 123 "));
    }

    @Test
    @DisplayName("Acepta formato Mercosur y normaliza")
    void formatoMercosur() {
        assertTrue(ValidadorPatente.esPatenteArgentinaValida("ab 123 cd"));
        assertEquals("AB123CD", ValidadorPatente.normalizar("ab 123 cd"));
    }

    @Test
    @DisplayName("Rechaza formatos incorrectos")
    void formatosInvalidos() {
        assertFalse(ValidadorPatente.esPatenteArgentinaValida("A123BC"));
        assertFalse(ValidadorPatente.esPatenteArgentinaValida("ABCD123"));
        assertFalse(ValidadorPatente.esPatenteArgentinaValida(null));
    }

    @Test
    @DisplayName("normalizar lanza excepción si es inválida")
    void normalizarInvalida() {
        assertThrows(IllegalArgumentException.class, () -> ValidadorPatente.normalizar("123ABC"));
    }
}
